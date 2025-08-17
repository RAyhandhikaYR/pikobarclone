package com.example.pikobarclone

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2

class JabarHariIniContentFragment : Fragment() {

    private lateinit var viewPager: ViewPager2
    private lateinit var sliderAdapter: SliderAdapter
    private lateinit var dotsIndicatorContainer: LinearLayout
    private val imageList = mutableListOf<Int>()
    private val sliderHandler = Handler(Looper.getMainLooper())
    private var dots: Array<ImageView?> = arrayOf()

    private val sliderRunnable = Runnable {
        val nextItem = if (viewPager.currentItem + 1 < imageList.size) {
            viewPager.currentItem + 1
        } else { 0 }
        viewPager.setCurrentItem(nextItem, true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_jabar_hari_ini_content, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupBannerSlider(view)
    }

    override fun onResume() {
        super.onResume()
        sliderHandler.postDelayed(sliderRunnable, 3000)
    }

    override fun onPause() {
        super.onPause()
        sliderHandler.removeCallbacks(sliderRunnable)
    }

    private fun setupBannerSlider(view: View) {
        viewPager = view.findViewById(R.id.viewPagerSlider)
        dotsIndicatorContainer = view.findViewById(R.id.dotsIndicatorContainer)

        imageList.add(R.drawable.banner_pengumuman)
        imageList.add(R.drawable.banner_bogor)
        imageList.add(R.drawable.banner_tech_talk)

        sliderAdapter = SliderAdapter(imageList)
        viewPager.adapter = sliderAdapter

        createDotsIndicator()

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateDotsIndicator(position)

                sliderHandler.removeCallbacks(sliderRunnable)
                sliderHandler.postDelayed(sliderRunnable, 3000)
            }
        })
    }

    private fun createDotsIndicator() {
        dots = arrayOfNulls(imageList.size)
        for (i in imageList.indices) {
            dots[i] = ImageView(requireContext())
            dots[i]?.setImageDrawable(
                ContextCompat.getDrawable(requireContext(), R.drawable.dot_indicator_inactive)
            )
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(8, 0, 8, 0)
            }
            dots[i]?.layoutParams = params
            dotsIndicatorContainer.addView(dots[i])
        }
        updateDotsIndicator(0)
    }

    private fun updateDotsIndicator(currentPosition: Int) {
        for (i in dots.indices) {
            val drawableId = if (i == currentPosition) {
                R.drawable.dot_indicator_active
            } else {
                R.drawable.dot_indicator_inactive
            }
            dots[i]?.setImageDrawable(
                ContextCompat.getDrawable(requireContext(), drawableId)
            )
        }
    }
}