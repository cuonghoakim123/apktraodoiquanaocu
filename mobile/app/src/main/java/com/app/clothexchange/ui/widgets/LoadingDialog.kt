package com.app.clothexchange.ui.widgets

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import com.app.clothexchange.databinding.DialogLoadingBinding

class LoadingDialog(context: Context) {
    
    private val dialog: Dialog = Dialog(context)
    private val binding: DialogLoadingBinding
    
    init {
        binding = DialogLoadingBinding.inflate(LayoutInflater.from(context))
        dialog.setContentView(binding.root)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)
    }
    
    fun show() {
        if (!dialog.isShowing) {
            dialog.show()
        }
    }
    
    fun dismiss() {
        if (dialog.isShowing) {
            dialog.dismiss()
        }
    }
    
    fun setMessage(message: String) {
        binding.tvMessage.text = message
    }
}












