
package pluh.pluh.pluh.nmp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import pluh.pluh.pluh.nmp.databinding.FragmentListProductBinding

class ListProductFragment : Fragment() {

    private lateinit var binding: FragmentListProductBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentListProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fragmentListProduct.layoutManager =
            LinearLayoutManager(requireContext())

    }
        override fun onResume() {
            super.onResume()

            val productService = ProductService(requireContext())

        productService.getProducts { products ->
            binding.fragmentListProduct.adapter = ProductAdapter(products)
        }
    }
}
