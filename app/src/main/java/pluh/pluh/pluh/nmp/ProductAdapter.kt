package pluh.pluh.pluh.nmp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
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
        val product = products[position]
        holder.itemView.setOnClickListener {
            val intent = android.content.Intent(
                holder.itemView.context,
                DetailActivity::class.java
            )

            intent.putExtra("product_id", product.id)
            holder.itemView.context.startActivity(intent)
        }

        holder.binding.txtName.text = product.name
        holder.binding.txtDescription.text = product.description
        holder.binding.txtStock.text = "Stok: ${product.stock ?: 0}"

        if (!product.imageUrl.isNullOrEmpty()) {
            Picasso.get()
                .load(product.imageUrl)
                .into(holder.binding.imgProduct)
        }




    }

    override fun getItemCount(): Int = products.size

    }