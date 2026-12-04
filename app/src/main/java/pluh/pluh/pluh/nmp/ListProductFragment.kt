package pluh.pluh.pluh.nmp

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONObject
import pluh.pluh.pluh.nmp.databinding.FragmentListProductBinding


class ListProductFragment : Fragment() {
    private lateinit var binding : FragmentListProductBinding
    var products = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        val volleyQueue = Volley.newRequestQueue(activity);
        val getProductsPath = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/get_products.php"
        val stringRequest = StringRequest(
            Request.Method.POST, getProductsPath,
            {
                Log.d("apiresult", it) //success
                val obj = JSONObject(it)
                if (obj.getString("result") == "SUCCESS") {
                    val data = obj.getJSONArray("data")
                    val sType = object : TypeToken<ArrayList<Product>>() {}.type
                    products = Gson().fromJson(data.toString(), sType)
                    updateList()
                    Log.d("apiresult", products.toString())
                }
            },
            {
                Log.e("apiresult", it.toString()) // error
            })
        volleyQueue.add(stringRequest)
    }

    // shows/updates the product list on screen
    fun updateList() {
        val lm = LinearLayoutManager(activity) // puts the cards in one vertical list

        // bidnind.root = recyclerview
        with(binding.root) {
            layoutManager = lm

            // list size does not change when items change
            setHasFixedSize(true)

            // fills the list with product cards
            adapter = ProductAdapter(products)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentListProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

}