package com.example.qckt02_khovttthchnh

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.qckt02_khovttthchnh.databinding.ItemVatTu2108Binding

class VatTuAdapter_2108(
    private val ds: MutableList<VatTu>,
    private val onClick: (VatTu) -> Unit
) : RecyclerView.Adapter<VatTuAdapter_2108.VH>() {

    class VH(val b: ItemVatTu2108Binding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(ItemVatTu2108Binding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount(): Int = ds.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = ds[position]
        holder.b.txtDongChinh2108.text = "${item.maVatTu_2108} | ${item.tenVatTu_2108} | SL: ${item.tonDau_2108}"
        holder.b.txtDongPhu2108.text = "${item.tenVietTat_2108} | ${item.nhomPhanLoai_2108}"
        holder.itemView.setOnClickListener { onClick(item) }
    }
}