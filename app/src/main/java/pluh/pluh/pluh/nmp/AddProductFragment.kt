
package pluh.pluh.pluh.nmp

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import pluh.pluh.pluh.nmp.databinding.FragmentAddProductBinding

class AddProductFragment : Fragment() {

    private var _binding: FragmentAddProductBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnAdd.setOnClickListener {
            addProduct()
        }

        val kategori = arrayOf(
            "Pilih Kategori",
            "Makanan", "Minuman", "Snack", "Lainnya"
        )

        val adapter = android.widget.ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            kategori
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerCategory.adapter = adapter
    }

    private fun addProduct() {
        val name = binding.edtName.text.toString().trim()
        val description = binding.edtDescription.text.toString().trim()
        val stock = binding.edtStock.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()
        val available = binding.checkAvailable.isChecked

        val stockType = if (binding.radioReadyStock.isChecked) {
            "Ready Stock"
        } else {
            "Pre-Order"
        }

        if (name.isEmpty() ||
            description.isEmpty() ||
            stock.isEmpty() ||
            category == "Pilih Kategori"
        ) {
            Toast.makeText(
                requireContext(),
                "Semua kolom wajib diisi",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val q = Volley.newRequestQueue(requireContext())
        val url = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/add_product.php"

        Log.d("addresult", "URL yang dipakai: $url")

        val req = object : StringRequest(
            Request.Method.POST,
            url,
            Response.Listener { response ->
                Log.d("addresult", "RESPONSE: $response")

                val obj = JSONObject(response)

                if (obj.getString("result") == "SUCCESS") {
                    Toast.makeText(
                        requireContext(),
                        "Produk berhasil ditambahkan",
                        Toast.LENGTH_SHORT
                    ).show()

                    binding.edtName.text.clear()
                    binding.edtDescription.text.clear()
                    binding.edtStock.text.clear()

                    binding.spinnerCategory.setSelection(0)
                    binding.radioReadyStock.isChecked = true
                    binding.checkAvailable.isChecked = false

                } else {
                    Toast.makeText(
                        requireContext(),
                        obj.getString("message"),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            Response.ErrorListener { error ->
                Log.e("addresult", "ERROR TYPE: ${error.javaClass.simpleName}")
                Log.e("addresult", "ERROR DETAIL: $error")
                Log.e("addresult", "CAUSE: ${error.cause}")

                if (error.networkResponse != null) {
                    Log.e(
                        "addresult",
                        "STATUS CODE: ${error.networkResponse.statusCode}"
                    )

                    val response = String(
                        error.networkResponse.data,
                        Charsets.UTF_8
                    )

                    Log.e("addresult", "RESPONSE: $response")
                } else {
                    Log.e("addresult", "NETWORK RESPONSE: null")
                }

                Toast.makeText(
                    requireContext(),
                    "Gagal menambah produk",
                    Toast.LENGTH_SHORT
                ).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()


                params["name"] = name
                params["description"] = description
                params["stock"] = stock
                params["category"] = category
                params["stock_type"] = stockType
                params["available"] = if (available) "1" else "0"

                Log.d("addresult", "DATA DIKIRIM: $params")

                return params
            }
        }

        q.add(req)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
