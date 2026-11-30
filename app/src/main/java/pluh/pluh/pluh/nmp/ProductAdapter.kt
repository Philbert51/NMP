package pluh.pluh.pluh.nmp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import pluh.pluh.pluh.nmp.databinding.ItemProductBinding

class ProductAdapter (val products: ArrayList<Product>)
    : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

        private lateinit var binding : ItemProductBinding

    class ProductViewHolder(val binding: ItemProductBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        // inflate ItemProductBinding here, return ProductViewHolder(binding)
        binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context))
        return ProductViewHolder(binding);
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        // with(holder.binding) { txtName.text = products[position].name ... }
        // Picasso for the image, setOnClickListener → DetailActivity
    }

    override fun getItemCount(): Int = products.size

    }