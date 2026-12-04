package pluh.pluh.pluh.nmp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pluh.pluh.pluh.nmp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    var username = "admin"
    var password = "admin123"
    private lateinit var binding : ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(this.layoutInflater)
        setContentView(binding.root)
        // if username correct
        binding.ipAddress.setText(MainActivity.IP_ADDRESS)
        binding.btnLogin.setOnClickListener {
            if (binding.txtUsername.text.toString() == username &&
                binding.txtPassword.text.toString() == password) {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()

                // empty field keeps the default ip
                val ip = binding.ipAddress.text.toString().trim()
                if (ip.isNotEmpty()) {
                    MainActivity.IP_ADDRESS = ip
                }
            }
            // if password or username is wrong
            else {
                Toast.makeText(this, "Wrong username or password", Toast.LENGTH_SHORT).show()
            }
        }
        // show the default ip so the user only edits it when needed

    }
}