package pember.qiqi.tugas3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)
        val tvGender = findViewById<TextView>(R.id.tvGender)
        val tvHobi = findViewById<TextView>(R.id.tvHobi)

        val user = intent.getSerializableExtra("DATA_USER") as User

        user?.let {
            tvNama.text = "Nama: ${it.nama}"
            tvNim.text = "NIM: ${it.nim}"
            tvProdi.text = "Prodi: ${it.prodi}"
            tvGender.text = "Gender: ${it.gender}"
            tvHobi.text = "Hobi: ${it.hobi}"
        }
    }
}