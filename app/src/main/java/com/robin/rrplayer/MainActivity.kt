
package com.robin.rrplayer

import android.net.Uri
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : ComponentActivity() {

    private var player: ExoPlayer? = null
    private lateinit var playerView: PlayerView
    private lateinit var status: TextView

    private val openMedia = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            playMedia(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        player = ExoPlayer.Builder(this).build()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 30, 20, 20)
            setBackgroundColor(0xFF101018.toInt())
        }

        val title = TextView(this).apply {
            text = "RR PLAYER"
            textSize = 28f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 10, 0, 20)
        }

        status = TextView(this).apply {
            text = "Welcome to RR PLAYER"
            textSize = 16f
            setTextColor(0xFFBBBBBB.toInt())
            setPadding(0, 10, 0, 20)
        }

        playerView = PlayerView(this).apply {
            player = this@MainActivity.player
            useController = true
        }

        val openButton = Button(this).apply {
            text = "OPEN AUDIO / VIDEO"
            setOnClickListener {
                openMedia.launch(arrayOf("audio/*", "video/*"))
            }
        }

        root.addView(title)
        root.addView(status)
        root.addView(
            playerView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )
        root.addView(openButton)

        setContentView(root)
    }

    private fun playMedia(uri: Uri) {
        val mediaItem = MediaItem.fromUri(uri)
        player?.setMediaItem(mediaItem)
        player?.prepare()
        player?.play()
        status.text = "Now Playing"
    }

    override fun onStop() {
        super.onStop()
        player?.release()
        player = null
    }
}
