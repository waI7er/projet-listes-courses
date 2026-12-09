package fr.example.listecourses

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import fr.example.listecourses.data.ShoppingItem
import fr.example.listecourses.data.ShoppingRepository
import fr.example.listecourses.reminders.ReminderScheduler
import fr.example.listecourses.ui.ShoppingViewModel

class MainActivity : Activity() {
    private val categories = listOf("Fruits & légumes", "Produits frais", "Épicerie", "Boissons", "Maison", "Autres")
    private lateinit var model: ShoppingViewModel
    private lateinit var itemList: LinearLayout
    private lateinit var countLabel: TextView
    private lateinit var nameInput: EditText
    private lateinit var quantityInput: EditText
    private lateinit var categoryInput: Spinner
    private lateinit var emptyLabel: TextView

    private val paper = Color.rgb(247, 248, 243)
    private val ink = Color.rgb(30, 41, 36)
    private val muted = Color.rgb(101, 115, 107)
    private val forest = Color.rgb(37, 92, 73)
    private val mint = Color.rgb(230, 242, 234)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        model = ShoppingViewModel(ShoppingRepository(this))
        buildScreen()
        renderItems()
    }

    private fun buildScreen() {
        val scroll = ScrollView(this).apply { setBackgroundColor(paper); clipToPadding = false }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(28))
        }
        scroll.addView(page)

        page.addView(label("LISTE DU QUOTIDIEN", 12, forest, true).withBottom(8))
        page.addView(label("Mes courses", 32, ink, true).withBottom(3))
        page.addView(label("Tout ce qu'il vous faut, au même endroit.", 15, muted).withBottom(22))

        val progressCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(16))
            background = rounded(mint, 20)
        }
        progressCard.addView(label("À ne pas oublier", 15, forest, true).withBottom(5))
        countLabel = label("0 article restant", 14, ink)
        progressCard.addView(countLabel)
        page.addView(progressCard.withBottom(22))

        page.addView(label("Ajouter un article", 19, ink, true).withBottom(10))
        nameInput = EditText(this).apply {
            hint = "Ex. tomates"
            textSize = 15f
            isSingleLine = true
            imeOptions = EditorInfo.IME_ACTION_DONE
            setPadding(dp(14), 0, dp(14), 0)
            background = rounded(white, 14, Color.rgb(222, 229, 222))
        }
        page.addView(nameInput.withHeight(dp(52)).withBottom(10))

        val details = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        quantityInput = EditText(this).apply {
            hint = "Qté"
            textSize = 15f
            isSingleLine = true
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
            setText("1")
            gravity = Gravity.CENTER
            background = rounded(white, 14, Color.rgb(222, 229, 222))
        }
        details.addView(quantityInput.withSize(dp(74), dp(50)))
        categoryInput = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, categories)
            background = rounded(white, 14, Color.rgb(222, 229, 222))
        }
        val categoryParams = LinearLayout.LayoutParams(0, dp(50), 1f).apply { leftMargin = dp(10) }
        details.addView(categoryInput, categoryParams)
        page.addView(details.withBottom(10))

        val addButton = actionButton("+   Ajouter à la liste", forest, white).apply {
            setOnClickListener { addItem() }
        }
        page.addView(addButton.withHeight(dp(52)).withBottom(24))
        nameInput.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_DONE) { addItem(); true } else false
        }

        val listHeader = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        listHeader.addView(label("Ma liste", 20, ink, true), LinearLayout.LayoutParams(0, dp(34), 1f))
        val clearButton = label("Effacer terminés", 13, forest, true).apply {
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(6), dp(8), dp(6))
            setOnClickListener { model.clearCompleted(); renderItems() }
        }
        listHeader.addView(clearButton)
        page.addView(listHeader.withBottom(8))

        emptyLabel = label("Votre liste est vide.\nAjoutez votre premier article ci-dessus.", 14, muted).apply {
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(25), dp(16), dp(25))
            background = rounded(white, 16)
        }
        page.addView(emptyLabel.withBottom(8))
        itemList = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        page.addView(itemList)

        val reminder = actionButton("◷   Me rappeler dans 30 minutes", Color.rgb(236, 239, 232), forest).apply {
            setOnClickListener { requestReminder() }
        }
        page.addView(reminder.withHeight(dp(50)).withTop(20))
        page.addView(label("Vos articles restent enregistrés sur cet appareil.", 12, muted).withTop(12))

        setContentView(scroll)
    }

    private fun addItem() {
        val name = nameInput.text?.toString().orEmpty()
        if (!model.add(name, quantityInput.text?.toString().orEmpty(), categoryInput.selectedItem?.toString() ?: "Autres")) {
            nameInput.error = "Saisissez un article"
            nameInput.requestFocus()
            return
        }
        nameInput.text.clear()
        quantityInput.setText("1")
        renderItems()
    }

    private fun renderItems() {
        itemList.removeAllViews()
        emptyLabel.visibility = if (model.items.isEmpty()) View.VISIBLE else View.GONE
        model.items.forEach { item -> itemList.addView(itemRow(item).withBottom(8)) }
        countLabel.text = when (model.remaining) {
            0 -> if (model.items.isEmpty()) "Votre prochaine liste commence ici." else "Tout est dans le panier !"
            1 -> "1 article restant sur ${model.items.size}"
            else -> "${model.remaining} articles restants sur ${model.items.size}"
        }
    }

    private fun itemRow(item: ShoppingItem): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(8), dp(8), dp(10), dp(8))
            background = rounded(white, 16)
        }
        val check = CheckBox(this).apply {
            isChecked = item.checked
            buttonTintList = android.content.res.ColorStateList.valueOf(forest)
            setOnCheckedChangeListener { _, checked ->
                if (checked != item.checked) { model.toggle(item.id); renderItems() }
            }
        }
        row.addView(check, LinearLayout.LayoutParams(dp(42), dp(48)))
        val textBlock = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_VERTICAL }
        val title = label(item.name, 16, if (item.checked) muted else ink, true)
        if (item.checked) title.paintFlags = title.paintFlags or 16
        textBlock.addView(title)
        textBlock.addView(label("${item.category}  ·  Qté ${item.quantity}", 12, muted).withTop(3))
        row.addView(textBlock, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        val delete = label("×", 25, muted, true).apply {
            gravity = Gravity.CENTER
            setOnClickListener { model.remove(item.id); renderItems() }
        }
        row.addView(delete, LinearLayout.LayoutParams(dp(38), dp(44)))
        return row
    }

    private fun requestReminder() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), REQUEST_NOTIFICATIONS)
        } else {
            ReminderScheduler.schedule(this)
            Toast.makeText(this, "Rappel programmé dans 30 minutes", Toast.LENGTH_LONG).show()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_NOTIFICATIONS) {
            if (grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
                ReminderScheduler.schedule(this)
                Toast.makeText(this, "Rappel programmé dans 30 minutes", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Permission refusée : vous pouvez toujours utiliser votre liste.", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean = false) = TextView(this).apply {
        this.text = text; textSize = size.toFloat(); setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
    }

    private fun actionButton(text: String, backgroundColor: Int, textColor: Int) = Button(this).apply {
        this.text = text; isAllCaps = false; textSize = 15f; setTextColor(textColor)
        setTypeface(typeface, Typeface.BOLD)
        background = rounded(backgroundColor, 14)
        stateListAnimator = null
    }

    private fun rounded(color: Int, radius: Int, stroke: Int? = null) = GradientDrawable().apply {
        setColor(color); cornerRadius = dp(radius).toFloat()
        if (stroke != null) setStroke(dp(1), stroke)
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
    private fun View.withBottom(value: Int): View { (layoutParams as? ViewGroup.MarginLayoutParams)?.bottomMargin = dp(value); if (layoutParams == null) layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = dp(value) }; return this }
    private fun View.withTop(value: Int): View { layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(value) }; return this }
    private fun View.withHeight(height: Int): View { layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, height); return this }
    private fun View.withSize(width: Int, height: Int): View { layoutParams = LinearLayout.LayoutParams(width, height); return this }

    companion object { private const val REQUEST_NOTIFICATIONS = 51 }
}

