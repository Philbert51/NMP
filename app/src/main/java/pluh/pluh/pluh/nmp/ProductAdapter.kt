package pluh.pluh.pluh.nmp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import pluh.pluh.pluh.nmp.databinding.ItemProductBinding

class ProductAdapter(
    val products: ArrayList<Product>,
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(val binding: ItemProductBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        with(holder.binding) {
            txtName.text = product.name
            txtDescription.text = product.description
            txtStock.text = "Stok: ${product.stock}"



        }
    }

    override fun getItemCount(): Int = products.size
}