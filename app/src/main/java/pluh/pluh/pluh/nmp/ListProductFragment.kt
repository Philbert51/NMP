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
import pluh.pluh.pluh.nmp.databinding.FragmentListProductBinding


class ListProductFragment : Fragment() {
    private lateinit var binding : FragmentListProductBinding


    var products = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()

        val q = Volley.newRequestQueue(activity)
        val url = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/get_products.php"

        val stringRequest = StringRequest(
            Request.Method.POST, url,
            { response ->
                Log.d("apiresult", response)

                val sType = object : TypeToken<ArrayList<Product>>() {}.type
                products = Gson().fromJson(response, sType)

                updateList()

                Log.d("apiresult", products.toString())
            },
            { error ->
                Log.e("apiresult", error.toString())
            }
        )

        q.add(stringRequest)
    }
    // update the recyclerview's list
    fun updateList() {
        val lm = LinearLayoutManager(activity)
        with(binding.root) {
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