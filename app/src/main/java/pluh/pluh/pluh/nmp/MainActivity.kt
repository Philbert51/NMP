package pluh.pluh.pluh.nmp


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import pluh.pluh.pluh.nmp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.viewPager.adapter = object : FragmentStateAdapter(this) {

            override fun getItemCount(): Int = 2

            override fun createFragment(position: Int) =
                if (position == 0) {
                    ListProductFragment()
                } else {
                    AddProductFragment()
                }
        }
        binding.navList.setOnClickListener {
            binding.viewPager.currentItem = 0
        }

        binding.navAdd.setOnClickListener {
            binding.viewPager.currentItem = 1
        }
    }
}