package pluh.pluh.pluh.nmp

import android.content.Intent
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

    //tells how many items the list have.
    override fun getItemCount(): Int {
        return products.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        //tell the card what data goes into what field
        holder.binding.txtName.text = products[position].name
        holder.binding.txtDescription.text = products[position].description
        holder.binding.txtStock.text = "Stock : ${products[position].stock.toString()}"

        holder.binding.root.setOnClickListener {
                view ->
            val intent = Intent(view.context, DetailActivity::class.java)
            intent.putExtra("product_id", products[position].id)
            view.context.startActivity(intent)
        }
            if (!products[position].imageUrl.isNullOrEmpty()) {
                // load image if imageUrl is not null or empty
                Picasso.get()
                    .load("http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/images/${products[position].imageUrl.toString()}")
                    .error(R.drawable.bg_image_placeholder) // fallback image
                    .into(holder.binding.imgProduct)
            }
            else {
                holder.binding.imgProduct.setImageResource(R.drawable.bg_image_placeholder)
            }
        }
    }