
package pluh.pluh.pluh.nmp

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import pluh.pluh.pluh.nmp.databinding.FragmentAddProductBinding
import java.io.ByteArrayOutputStream


class AddProductFragment : Fragment() {

    private var _binding: FragmentAddProductBinding? = null
    private val binding get() = _binding!!
    val REQUEST_IMAGE_CAPTURE = 3
    var imageBase64 = "" // photo as text, filled after taking a photo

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
        binding.addProductImage.setOnClickListener {

            // ask for camera permission first if it was not given yet
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.CAMERA), REQUEST_IMAGE_CAPTURE)
            } else {
                openCamera()
            }
        }

        // put placeholder image on launch
        binding.addProductImage.setImageResource(R.drawable.bg_image_placeholder)
    }

    private fun openCamera() {
        val i = Intent() // create empty intent for implicit intent
        i.action = MediaStore.ACTION_IMAGE_CAPTURE // adnroid asks for an app that captures image
        startActivityForResult(i, REQUEST_IMAGE_CAPTURE) // open camera and wait for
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
                    Toast.makeText(requireContext(), "Produk berhasil ditambahkan", Toast.LENGTH_SHORT).show()

                    // clear fields
                    binding.edtName.text.clear()
                    binding.edtDescription.text.clear()
                    binding.edtStock.text.clear()
                    imageBase64 = ""
                    // set imageview to default placeholder
                    binding.addProductImage.setImageResource(R.drawable.bg_image_placeholder)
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
            override fun getParams() = hashMapOf(
                "name" to name,
                "description" to description,
                "stock" to stock,
                "category" to category,
                "stockType" to stockType,
                "available" to if (available) "1" else "0",
                "image" to imageBase64
            )
        }
        q.add(req)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        // open the camera only if the user said yes
        if (requestCode == REQUEST_IMAGE_CAPTURE) {

            // list comes back empty if the popup was closed without an answer
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            }
            // user said no
            else{
                Toast.makeText(requireContext(), "Izin kamera dibutuhkan", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)
        // photo came back from the camera, and the user didn't press cancel
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == Activity.RESULT_OK) {
            val extras = data!!.extras // extra data sent back by the camera
            val imageBitmap: Bitmap = extras!!.get("data") as Bitmap // small version of the photo

            // turn the photo into text(base64) so it can be sent to the server
            val stream = ByteArrayOutputStream()
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 90, stream)
            imageBase64 = Base64.encodeToString(stream.toByteArray(), Base64.DEFAULT)
            binding.addProductImage.setImageBitmap(imageBitmap)//set the image
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}
