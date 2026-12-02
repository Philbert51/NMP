package pluh.pluh.pluh.nmp

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class ProductService(context: Context){
    private val queue = Volley.newRequestQueue(context)
    private  val url =  "http://10.0.2.2/MyProduct/get_products.php"

    fun getProducts(callback: (ArrayList<Product>) -> Unit) {

        val request = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,
            { response ->

                val products = ArrayList<Product>()

                for (i in 0 until response.length()) {
                    try {
                        val item = response.getJSONObject(i)

                        val product = Product(
                            id = item.getInt("id"),
                            name = item.getString("name"),
                            description = item.getString("description"),
                            imageUrl = if (item.isNull("imageUrl") || item.optString("imageUrl").isEmpty()) {
                                null
                            } else {
                                "http://10.0.2.2/MyProduct/images/${item.getString("imageUrl")}"
                            },
                            stock = item.getInt("stock")
                        )

                        products.add(product)

                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }

                callback(products)
            },
            { error ->
                error.printStackTrace()
            }
        )

        queue.add(request)
    }

}