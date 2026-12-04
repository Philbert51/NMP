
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

    private var productId = -1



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
                "${binding.txtName.text}\nKategori: ${binding.txtCategory.text}\n${binding.txtDescription.text}\nTipe stok: ${binding.txtStockInfo.text}\nStok: ${binding.txtStock.text}"
            )
            startActivity(Intent.createChooser(i, "Bagikan produk"))
        }

        productId = intent.getIntExtra("product_id", -1)
        loadDetail(productId)
    }

    private fun loadDetail(productId: Int) {
        val volleyQueue = Volley.newRequestQueue(this)
        val url = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/get_products.php"

        val stringRequest = StringRequest(
            Request.Method.GET, url,
            { response ->
                Log.d("detailresult", response)
                val obj = JSONObject(response)
                if (obj.getString("result").uppercase() == "SUCCESS") {
                    val data = obj.getJSONArray("data")
                    for (i in 0 until data.length()) {
                        val datum = data.getJSONObject(i)
                        if (datum.getInt("id") == productId) {
                            showProduct(datum)
                            break
                        }
                    }
                }
            },
            {
                Log.e("detailresult", it.message.toString())
                Toast.makeText(this, "Gagal memuat data", Toast.LENGTH_SHORT).show()
            })
        volleyQueue.add(stringRequest)
    }
    private fun showProduct(o: JSONObject) {
        val stock = o.getInt("stock")
        binding.txtName.text = o.getString("name")
        binding.txtDescription.text = o.getString("description")
        binding.txtStock.text = stock.toString()

        // show category, or "-" if empty
        if (o.isNull("category")) {
            binding.txtCategory.text = "-"
        } else {
            binding.txtCategory.text = o.getString("category")
        }

        // show stock type and if it is for sale (1 = yes, 0 = no)
        var stockType = "-"
        if (!o.isNull("stockType")) {
            stockType = o.getString("stockType")
        }
        var saleText = "Tidak dijual"
        if (!o.isNull("available") && o.getInt("available") == 1) {
            saleText = "Dijual"
        }
        binding.txtStockInfo.text = "$stockType - $saleText"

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
            val img = o.getString("imageUrl") // file name of the photo in the images folder
            if (!img.isNullOrEmpty()) {
                val fullUrl = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/images/$img"
                Log.d("detailresult", "load gambar: $fullUrl")
                Picasso.get()
                    .load(fullUrl)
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
                "id" to productId.toString(),
                "delta" to delta.toString()
            )
        }
        queue.add(postRequest)
    }
}
