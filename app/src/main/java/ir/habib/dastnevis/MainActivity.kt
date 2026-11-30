package ir.habib.dastnevis

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.provider.MediaStore
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : ComponentActivity() {
    private lateinit var imageView: ImageView
    private lateinit var status: TextView
    private var selectedBitmap: Bitmap? = null

    private val camera = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val bmp = result.data?.extras?.get("data") as? Bitmap
            if (bmp != null) {
                selectedBitmap = bmp
                imageView.setImageBitmap(bmp)
                status.text = "عکس دریافت شد. مرحله بعد: تشخیص دست‌خط"
            } else status.text = "عکس دریافت نشد؛ دوباره امتحان کنید."
        }
    }

    private val gallery = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            contentResolver.openInputStream(uri)?.use {
                selectedBitmap = BitmapFactory.decodeStream(it)
                imageView.setImageBitmap(selectedBitmap)
                status.text = "تصویر انتخاب شد. مرحله بعد: تشخیص دست‌خط"
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 28, 24, 24)
            layoutDirection = android.view.View.LAYOUT_DIRECTION_RTL
            setBackgroundColor(0xFFF4F7F9.toInt())
        }
        fun button(label: String, action: () -> Unit) {
            val b = Button(this).apply { text = label; textSize = 17f; isAllCaps = false }
            root.addView(b, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 58).apply { bottomMargin = 10 })
            b.setOnClickListener { action() }
        }
        val title = TextView(this).apply {
            text = "دست‌نویس حبیب"
            textSize = 27f
            setTextColor(0xFF173B50.toInt())
            gravity = Gravity.CENTER
        }
        root.addView(title, LinearLayout.LayoutParams(-1, 70))
        val subtitle = TextView(this).apply {
            text = "اسکن هوشمند دست‌خط فارسی"
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(0xFF526875.toInt())
        }
        root.addView(subtitle, LinearLayout.LayoutParams(-1, 42))
        button("عکس‌برداری با دوربین") {
            camera.launch(Intent(MediaStore.ACTION_IMAGE_CAPTURE))
        }
        button("انتخاب عکس از گالری") { gallery.launch("image/*") }
        imageView = ImageView(this).apply {
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            setBackgroundColor(0xFFE2E9ED.toInt())
        }
        root.addView(imageView, LinearLayout.LayoutParams(-1, 0, 1f).apply {
            topMargin = 12
            bottomMargin = 12
        })
        status = TextView(this).apply {
            text = "برای شروع، از نوشته عکس بگیرید."
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(0xFF173B50.toInt())
        }
        root.addView(status, LinearLayout.LayoutParams(-1, 56))
        val note = TextView(this).apply {
            text = "نسخه آزمایشی: دوربین و انتخاب تصویر فعال است. موتور تشخیص فارسی و خروجی Word هنوز اضافه نشده است."
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(0xFF657781.toInt())
        }
        root.addView(note, LinearLayout.LayoutParams(-1, 60))
        setContentView(root)
    }
}
