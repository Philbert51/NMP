package pluh.pluh.pluh.nmp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import pluh.pluh.pluh.nmp.databinding.ItemProductBinding

class ProductAdapter (val products: ArrayList<Product>)
    : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(val binding: ItemProductBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding);
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        //tell the card what data goes into what property
        with(holder.binding) {
            txtName.text = products[position].name
            txtDescription.text = products[position].description
            txtStock.text = "Stock: ${products[position].stock}"
        }
    }

    override fun getItemCount(): Int = products.size

    }