package pluh.pluh.pluh.nmp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import android.util.Log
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
        val product = products[position]


        holder.binding.txtName.text = product.name
        holder.binding.txtDescription.text = product.description
        holder.binding.txtStock.text = "Stock : ${product.stock}"
        // show category, or "-" if empty
        holder.binding.txtCategory.text = product.category ?: "-"
        // show stock type and if it is for sale (1 = yes, 0 = no)
        val saleText = if (product.available == 1) "Dijual" else "Tidak dijual"
        holder.binding.txtStockInfo.text = "${product.stockType ?: "-"} - $saleText"


        holder.binding.root.setOnClickListener {
            val intent = Intent(
                    it.context,
                    DetailActivity::class.java
                )

            intent.putExtra("product_id", product.id)
            holder.itemView.context.startActivity(intent)

        }


        if (!product.imageUrl.isNullOrEmpty()) {
            val imageUrl = "http://${MainActivity.IP_ADDRESS}/${MainActivity.PATH}/images/${product.imageUrl}"

            Log.d("imageDebug", "NAMA FILE: ${product.imageUrl}")
            Log.d("imageDebug", "URL GAMBAR: $imageUrl")

            Picasso.get()
                .load(imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .error(R.drawable.bg_image_placeholder)
                .into(holder.binding.imgProduct)
        } else {
            Log.e("imageDebug", "IMAGE URL KOSONG")
            holder.binding.imgProduct.setImageResource(R.drawable.bg_image_placeholder)
        }
    }

}