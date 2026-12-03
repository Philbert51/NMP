package pluh.pluh.pluh.nmp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import pluh.pluh.pluh.nmp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        // server address for all PHP web services, change the IP here only
        const val IP_ADDRESS = "192.168.18.10"
        const val PATH = "xampp/htdocs/nmp"

        // other files use MainActivity.property
        // in this file only the variable name
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tampilkan ListProductFragment saat aplikasi pertama kali dibuka
        if (savedInstanceState == null) {
            replaceFragment(ListProductFragment())
        }

        // Navigasi saat item BottomNavigation diklik
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_list_product -> {
                    replaceFragment(ListProductFragment())
                    true
                }
                R.id.nav_add_product -> {
                    replaceFragment(AddProductFragment())
                    true
                }
                else -> false
            }
        }
    }



    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}