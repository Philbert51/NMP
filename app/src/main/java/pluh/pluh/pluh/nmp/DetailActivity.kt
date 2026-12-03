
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
import org.json.JSONObject
import android.content.Intent
import com.android.volley.Response
import pluh.pluh.pluh.nmp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    private var productId = ""



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }
        binding.btnPlusStock.setOnClickListener { updateStock(1) }
        binding.btnMinusStock.setOnClickListener { updateStock(-1) }

        binding.btnShare.setOnClickListener {
            val i = Intent(Intent.ACTION_SEND)
            i.type = "text/plain"
            i.putExtra(
                Intent.EXTRA_TEXT,
                "${binding.txtName.text}\n${binding.txtDescription.text}\nStok: ${binding.txtStock.text}"
            )
            startActivity(Intent.createChooser(i, "Bagikan produk"))
        }

        productId = intent.getStringExtra("product_id") ?: ""
        Log.d("detailresult", "ID PRODUK DITERIMA: $productId")
        loadDetail(productId)
    }

    private fun loadDetail(productId: String) {
        val volleyQueue = Volley.newRequestQueue(this)
        val url = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/get_products.php"

        val stringRequest = StringRequest(
            Request.Method.POST, url,
            { response ->
                Log.d("detailresult", response)

                try {
                    val data = org.json.JSONArray(response)
                    var found = false

                    for (i in 0 until data.length()) {
                        val datum = data.getJSONObject(i)

                        Log.d(
                            "detailresult",
                            "ID DATABASE: ${datum.getString("id")}, ID KLIK: $productId"
                        )

                        if (datum.getString("id") == productId) {
                            showProduct(datum)
                            found = true
                            break
                        }
                    }

                    if (!found) {
                        Toast.makeText(this, "Produk tidak ditemukan", Toast.LENGTH_SHORT).show()
                    }

                } catch (e: Exception) {
                    Log.e("detailresult", "Error membaca data: ${e.message}")
                    Toast.makeText(this, "Format data produk salah", Toast.LENGTH_SHORT).show()
                }
            },
            { error ->
                Log.e("detailresult", error.toString())
                Toast.makeText(this, "Gagal memuat data", Toast.LENGTH_SHORT).show()
            }
        )

        volleyQueue.add(stringRequest)
    }
    private fun showProduct(o: JSONObject) {
        Log.d("detailresult", "DATA PRODUK DITEMUKAN: $o")

        val stock = o.getInt("stock")
        binding.txtName.text = o.getString("name")
        binding.txtDescription.text = o.getString("description")
        binding.txtStock.text = stock.toString()

        if (stock > 0) {
            binding.txtBadge.text = "Tersedia"
            binding.txtBadge.setBackgroundResource(R.drawable.bg_badge_available)
            binding.txtBadge.setTextColor(ContextCompat.getColor(this, R.color.badge_available_text))
        } else {
            binding.txtBadge.text = "Habis"
            binding.txtBadge.setBackgroundResource(R.drawable.bg_badge_empty)
            binding.txtBadge.setTextColor(ContextCompat.getColor(this, R.color.badge_empty_text))
        }

        binding.imgProduct.setImageResource(R.drawable.bg_image_placeholder)

        if (!o.isNull("imageUrl")) {
            val img = o.getString("imageUrl")

            if (img.isNotEmpty()) {
                val fullUrl = if (img.startsWith("http")) img
                else "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/images/$img"

                Log.d("detailresult", "load gambar: $fullUrl")

                Picasso.get()
                    .load(fullUrl)
                    .placeholder(R.drawable.bg_image_placeholder)
                    .error(R.drawable.bg_image_placeholder)
                    .into(binding.imgProduct)
            }
        }
    }

    private fun updateStock(delta: Int) {
        val queue = Volley.newRequestQueue(this)
        val updateStockUrl = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/update_stock.php"

        val postRequest = object : StringRequest(Request.Method.POST, updateStockUrl,
            Response.Listener {
                Log.d("detailresult", it)
                loadDetail(productId)
            },
            Response.ErrorListener {
                Log.e("detailresult", it.message.toString())
                Toast.makeText(this, "Gagal mengubah stok", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams() = hashMapOf(
                "id" to productId,
                "delta" to delta.toString()
            )
        }
        queue.add(postRequest)
    }
}
