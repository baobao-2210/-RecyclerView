package com.example.tinh_tp;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TinhAdapter extends RecyclerView.Adapter<TinhAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Tinh> list;
    private ArrayList<Tinh> listOld;

    public TinhAdapter(Context context, ArrayList<Tinh> list) {
        this.context = context;
        this.list = list;
        this.listOld = new ArrayList<>(list);
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tinh, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Tinh tinh = list.get(position);
        holder.txtTen.setText(tinh.getTen());
        holder.txtDienTich.setText("Diện tích: " + tinh.getDienTich());
        holder.txtDanSo.setText("Dân số: " + tinh.getDanSo());

        holder.icon.setImageResource(tinh.getIcon());

        // Animation
        Animation animation = AnimationUtils.loadAnimation(context, R.anim.item_anim_fall);
        holder.itemView.startAnimation(animation);

        holder.itemView.setOnClickListener(v -> showPopup(tinh));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTen, txtDienTich, txtDanSo;
        ImageView icon;

        public ViewHolder(View itemView) {
            super(itemView);
            txtTen = itemView.findViewById(R.id.txtTen);
            txtDienTich = itemView.findViewById(R.id.txtDienTich);
            txtDanSo = itemView.findViewById(R.id.txtDanSo);
            icon = itemView.findViewById(R.id.iconTinh);
        }
    }

    // Search filter
    public void filter(String text) {
        list.clear();
        if (text.isEmpty()) {
            list.addAll(listOld);
        } else {
            text = text.toLowerCase();
            for (Tinh t : listOld) {
                if (t.getTen().toLowerCase().contains(text)) {
                    list.add(t);
                }
            }
        }
        notifyDataSetChanged();
    }

    // Popup chi tiết tỉnh
    private void showPopup(Tinh tinh) {
        View view = LayoutInflater.from(context).inflate(R.layout.popup_tinh, null);

        ImageView img = view.findViewById(R.id.popupIcon);
        TextView name = view.findViewById(R.id.popupTen);
        TextView dt = view.findViewById(R.id.popupDienTich);
        TextView ds = view.findViewById(R.id.popupDanSo);

        img.setImageResource(tinh.getIcon());
        name.setText(tinh.getTen());
        dt.setText("Diện tích: " + tinh.getDienTich());
        ds.setText("Dân số: " + tinh.getDanSo());

        AlertDialog dialog = new AlertDialog.Builder(context).setView(view).create();
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.show();

        view.startAnimation(AnimationUtils.loadAnimation(context, R.anim.fade_scale));
    }
}