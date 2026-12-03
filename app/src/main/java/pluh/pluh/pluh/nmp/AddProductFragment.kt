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
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddProductBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnAdd.setOnClickListener { addProduct() }

    }
    private fun addProduct() {
        val name = binding.edtName.text?.toString()?.trim()
        val description = binding.edtDescription.text?.toString()?.trim()
        val stock = binding.edtStock.text?.toString()?.trim()

        if (name.isNullOrEmpty() || description.isNullOrEmpty() || stock.isNullOrEmpty()) {
            Toast.makeText(requireContext(), "Semua kolom wajib diisi", Toast.LENGTH_SHORT).show()
            return
        }

        val q = Volley.newRequestQueue(requireContext())
        val url = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/add_product.php"

        val req = object : StringRequest(Request.Method.POST, url,
            Response.Listener {
                Log.d("addresult", it)
                val obj = JSONObject(it)
                if (obj.getString("result") == "SUCCESS") {
                    Toast.makeText(requireContext(), "Produk berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                    binding.edtName.text.clear()
                    binding.edtDescription.text.clear()
                    binding.edtStock.text.clear()
                } else {
                    Toast.makeText(requireContext(), obj.getString("message"), Toast.LENGTH_SHORT).show()
                }
            },
            Response.ErrorListener {
                Log.e("addresult", it.message.toString())
                Toast.makeText(requireContext(), "Gagal menambah produk", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams() = hashMapOf(
                "name" to name,
                "description" to description,
                "stock" to stock
            )
        }
        q.add(req)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

