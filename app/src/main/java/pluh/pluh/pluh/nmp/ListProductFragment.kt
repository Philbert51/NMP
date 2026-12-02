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

    val IP_ADDRESS = "192.168.18.10"

    var products = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
        }
    }

    override fun onResume() {
        super.onResume()
        val q = Volley.newRequestQueue(activity);
        val url = "http://$IP_ADDRESS/xampp/htdocs/nmp/get_products.php" // modify as you need
        val stringRequest = StringRequest(
            Request.Method.POST, url,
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
        q.add(stringRequest)
    }

    // update the recyclerview's list
    fun updateList() {
        val lm = LinearLayoutManager(activity)
        with(binding.fragmentListProduct) {
            layoutManager = lm
            setHasFixedSize(true)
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