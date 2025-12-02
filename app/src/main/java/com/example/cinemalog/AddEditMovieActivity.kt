package com.example.cinemalog

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.cinemalog.controllers.MovieController
import com.example.cinemalog.entities.Movie
import com.example.cinemalog.utils.GenreUtil
import com.example.cinemalog.utils.ImageUtil
import com.example.cinemalog.utils.ValidationUtil

class AddEditMovieActivity : AppCompatActivity() {

    private lateinit var imgPoster: ImageView
    private lateinit var btnSelectImage: Button
    private lateinit var edtTitle: EditText
    private lateinit var edtYear: EditText
    private lateinit var spinnerGenre: Spinner
    private lateinit var edtDirector: EditText
    private lateinit var ratingBar: RatingBar
    private lateinit var edtSynopsis: EditText
    private lateinit var btnSave: Button

    private var selectedPoster: Bitmap? = null
    private var isEditMode = false
    private var movieId: String? = null
    private var currentMovie: Movie? = null

    companion object {
        private const val REQUEST_IMAGE_CAPTURE = 1
        private const val REQUEST_IMAGE_GALLERY = 2
        private const val REQUEST_CAMERA_PERMISSION = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_movie)

        isEditMode = intent.getBooleanExtra("EDIT_MODE", false)
        movieId = intent.getStringExtra("MOVIE_ID")

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = if (isEditMode) {
            getString(R.string.edit_movie)
        } else {
            getString(R.string.add_new_movie)
        }

        initViews()
        setupGenreSpinner()
        setupListeners()

        if (isEditMode && movieId != null) {
            loadMovieData()
        }
    }

    private fun initViews() {
        imgPoster = findViewById(R.id.imgPoster)
        btnSelectImage = findViewById(R.id.btnSelectImage)
        edtTitle = findViewById(R.id.edtTitle)
        edtYear = findViewById(R.id.edtYear)
        spinnerGenre = findViewById(R.id.spinnerGenre)
        edtDirector = findViewById(R.id.edtDirector)
        ratingBar = findViewById(R.id.ratingBar)
        edtSynopsis = findViewById(R.id.edtSynopsis)
        btnSave = findViewById(R.id.btnSave)
    }

    private fun setupGenreSpinner() {
        val genres = GenreUtil.getGenresArray()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, genres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerGenre.adapter = adapter
    }

    private fun setupListeners() {
        btnSelectImage.setOnClickListener {
            showImageSourceDialog()
        }

        btnSave.setOnClickListener {
            saveMovie()
        }
    }

    private fun loadMovieData() {
        currentMovie = MovieController.getMovie(movieId!!)
        currentMovie?.let { movie ->
            edtTitle.setText(movie.title)
            edtYear.setText(movie.year.toString())
            edtDirector.setText(movie.director)
            edtSynopsis.setText(movie.synopsis)
            ratingBar.rating = movie.rating

            val genreIndex = GenreUtil.getGenreIndex(movie.genre)
            if (genreIndex >= 0) {
                spinnerGenre.setSelection(genreIndex)
            }

            if (movie.poster != null) {
                imgPoster.setImageBitmap(movie.poster)
                selectedPoster = movie.poster
            }
        }
    }

    private fun showImageSourceDialog() {
        val options = arrayOf(
            getString(R.string.take_photo),
            getString(R.string.choose_from_gallery)
        )

        AlertDialog.Builder(this)
            .setTitle(R.string.choose_image_source)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> openCamera()
                    1 -> openGallery()
                }
            }
            .show()
    }

    private fun openCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CAMERA),
                REQUEST_CAMERA_PERMISSION
            )
        } else {
            launchCamera()
        }
    }

    private fun launchCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(packageManager) != null) {
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE)
        } else {
            Toast.makeText(this, R.string.no_camera, Toast.LENGTH_SHORT).show()
        }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        if (intent.resolveActivity(packageManager) != null) {
            startActivityForResult(intent, REQUEST_IMAGE_GALLERY)
        } else {
            Toast.makeText(this, R.string.no_gallery, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == Activity.RESULT_OK) {
            when (requestCode) {
                REQUEST_IMAGE_CAPTURE -> {
                    val imageBitmap = data?.extras?.get("data") as? Bitmap
                    imageBitmap?.let {
                        selectedPoster = it
                        imgPoster.setImageBitmap(it)
                    }
                }
                REQUEST_IMAGE_GALLERY -> {
                    val imageUri = data?.data
                    imageUri?.let {
                        val bitmap = ImageUtil.decodeBitmapFromUri(this, it)
                        bitmap?.let { bmp ->
                            selectedPoster = bmp
                            imgPoster.setImageBitmap(bmp)
                        }
                    }
                }
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                launchCamera()
            } else {
                Toast.makeText(this, "Permiso de cámara denegado", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun saveMovie() {
        val title = ValidationUtil.getTextOrEmpty(edtTitle)
        val year = ValidationUtil.parseYear(edtYear)
        val genre = spinnerGenre.selectedItem.toString()
        val director = ValidationUtil.getTextOrEmpty(edtDirector)
        val rating = ratingBar.rating
        val synopsis = ValidationUtil.getTextOrEmpty(edtSynopsis)

        val validationError = ValidationUtil.validateMovieFields(title, year, genre)
        if (validationError != null) {
            Toast.makeText(this, validationError, Toast.LENGTH_LONG).show()
            return
        }

        if (isEditMode && currentMovie != null) {
            currentMovie?.apply {
                this.title = title
                this.year = year
                this.genre = genre
                this.director = director
                this.rating = rating
                this.synopsis = synopsis
                this.poster = selectedPoster
            }

            val result = MovieController.updateMovie(currentMovie!!)
            if (result.success) {
                Toast.makeText(this, R.string.movie_updated_success, Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
            }
        } else {
            val movie = Movie(
                title = title,
                year = year,
                genre = genre,
                director = director,
                rating = rating,
                synopsis = synopsis
            )
            movie.poster = selectedPoster

            val result = MovieController.createMovie(movie)
            if (result.success) {
                Toast.makeText(this, R.string.movie_added_success, Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}