
package pluh.pluh.pluh.nmp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.squareup.picasso.Picasso
import org.json.JSONArray
import org.json.JSONObject
import android.content.Intent
import pluh.pluh.pluh.nmp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        binding.btnShare.setOnClickListener {
            val i = Intent(Intent.ACTION_SEND)
            i.type = "text/plain"
            i.putExtra(
                Intent.EXTRA_TEXT,
                "${binding.txtName.text}\n${binding.txtDescription.text}\nStok: ${binding.txtStock.text}"
            )
            startActivity(Intent.createChooser(i, "Bagikan produk"))
        }

        val productId = intent.getIntExtra("product_id", -1)
        loadDetail(productId)
    }

    private fun loadDetail(productId: Int) {
        val q = Volley.newRequestQueue(this)
        val url = "http://10.0.2.2/MyProduct/get_products.php"

        val req = StringRequest(
            Request.Method.GET, url,
            { response ->
                Log.d("detailresult", response)
                val arr = JSONArray(response)
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    if (o.getInt("id") == productId) {
                        showProduct(o)
                        break
                    }
                }
            },
            {
                Log.e("detailresult", it.message.toString())
                Toast.makeText(this, "Gagal memuat data", Toast.LENGTH_SHORT).show()
            })
        q.add(req)
    }
    private fun showProduct(o: JSONObject) {
        val stock = o.getInt("stock")
        binding.txtName.text = o.getString("name")
        binding.txtDescription.text = o.getString("description")
        binding.txtStock.text = "$stock bungkus"

        if (stock > 0) {
            binding.txtBadge.text = "Tersedia"
            binding.txtBadge.setBackgroundResource(R.drawable.bg_badge_available)
            binding.txtBadge.setTextColor(ContextCompat.getColor(this, R.color.badge_available_text))
        } else {
            binding.txtBadge.text = "Habis"
            binding.txtBadge.setBackgroundResource(R.drawable.bg_badge_empty)
            binding.txtBadge.setTextColor(ContextCompat.getColor(this, R.color.badge_empty_text))
        }

        if (!o.isNull("imageUrl")) {
            val img = o.getString("imageUrl")
            if (img.isNotEmpty()) {
                val fullUrl = if (img.startsWith("http")) img
                else "http://10.0.2.2/MyProduct/images/$img"
                Log.d("detailresult", "load gambar: $fullUrl")
                Picasso.get()
                    .load(fullUrl)
                    .error(R.drawable.bg_image_placeholder)
                    .into(binding.imgProduct)
            }
        }
    }
}
