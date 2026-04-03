package pember.qiqi.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    lateinit var etNama: TextInputEditText
    lateinit var etNim: TextInputEditText
    lateinit var spinnerProdi: AutoCompleteTextView
    lateinit var radioGroup: RadioGroup

    // Daftar Chip Hobi (ID harus sesuai dengan XML)
    lateinit var chipMakan: Chip
    lateinit var chipGaming: Chip
    lateinit var chipOlahraga: Chip
    lateinit var chipTraveling: Chip
    lateinit var chipMembaca: Chip
    lateinit var chipMusik: Chip

    lateinit var btnSubmit: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        spinnerProdi = findViewById(R.id.spinnerProdi)
        radioGroup = findViewById(R.id.radioGroup)

        // Inisialisasi Hobi Baru
        chipMakan = findViewById(R.id.chipMakan)
        chipGaming = findViewById(R.id.chipGaming)
        chipOlahraga = findViewById(R.id.chipOlahraga)
        chipTraveling = findViewById(R.id.chipTraveling)
        chipMembaca = findViewById(R.id.chipMembaca)
        chipMusik = findViewById(R.id.chipMusik)

        btnSubmit = findViewById(R.id.btnSubmit)

        // 1. Update Daftar Prodi sesuai permintaan
        val prodiList = arrayOf(
            "Informatika",
            "Sipil",
            "Elektro",
            "Arsitektur",
            "Mesin",
            "Industri"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, prodiList)
        spinnerProdi.setAdapter(adapter)

        btnSubmit.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()
            val prodi = spinnerProdi.text.toString()

            if (nama.isEmpty() || nim.isEmpty() || prodi.isEmpty()) {
                Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedGenderId = radioGroup.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                "Tidak dipilih"
            }

            // 2. Logika Hobi yang diperbanyak
            val hobiList = mutableListOf<String>()
            if (chipMakan.isChecked) hobiList.add("Makan")
            if (chipGaming.isChecked) hobiList.add("Gaming")
            if (chipOlahraga.isChecked) hobiList.add("Olahraga")
            if (chipTraveling.isChecked) hobiList.add("Traveling")
            if (chipMembaca.isChecked) hobiList.add("Membaca")
            if (chipMusik.isChecked) hobiList.add("Musik")

            val hobi = if (hobiList.isNotEmpty()) hobiList.joinToString(", ") else "Tidak ada hobi"

            val user = User(nama, nim, prodi, gender, hobi)

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA_USER", user)
            startActivity(intent)
        }
    }
}