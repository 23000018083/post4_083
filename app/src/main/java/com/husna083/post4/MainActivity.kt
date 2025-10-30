package com.husna083.post4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.husna083.post4.databinding.ActivityMainBinding // Impor View Binding

class MainActivity : AppCompatActivity() {

    // Gunakan View Binding
    private lateinit var binding: ActivityMainBinding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Setup View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        // Isi spinner status
        val statusList = arrayOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)
        binding.spStatus.adapter = adapter

        updateOutput()

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val nik = binding.etNIK.text.toString()
            val kab = binding.etKabupaten.text.toString()
            val kec = binding.etKecamatan.text.toString()
            val desa = binding.etDesa.text.toString()
            val rt = binding.etRT.text.toString()
            val rw = binding.etRW.text.toString()
            val status = binding.spStatus.selectedItem.toString()

            val selectedGenderId = binding.rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                ""
            }

            if (nama.isEmpty() || nik.isEmpty() || kab.isEmpty() ||
                kec.isEmpty() || desa.isEmpty() || rt.isEmpty() ||
                rw.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val inserted = dbHelper.insertData(nama, nik, kab, kec, desa, rt, rw, gender, status)
            if (inserted) {
                Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                resetInput()
                updateOutput()
            } else {
                Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnReset.setOnClickListener {
            dbHelper.deleteAllData()
            updateOutput()
            resetInput()
            Toast.makeText(this, "Semua data dihapus!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetInput() {
        binding.etNama.text.clear()
        binding.etNIK.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRT.text.clear()
        binding.etRW.text.clear()
        binding.rgGender.clearCheck()
        binding.spStatus.setSelection(0)
    }

    private fun updateOutput() {
        val dataList = dbHelper.getAllData()
        val hasil = StringBuilder("Daftar Warga Negara:\n\n")

        if (dataList.isEmpty()) {
            hasil.append("Belum ada warga yang tersimpan.")
        } else {
            for (item in dataList) {
                hasil.append(item)
            }
        }
        binding.tvOutput.text = hasil.toString()
    }

    override fun onDestroy() {
        dbHelper.close() // Penting untuk menutup database
        super.onDestroy()
    }
}