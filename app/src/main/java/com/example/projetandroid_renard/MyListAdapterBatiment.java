package com.example.projetandroid_renard;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;

import java.util.List;

public class MyListAdapterBatiment extends ArrayAdapter<String> {


    private Activity context;
    private List<Batiment> batimentList;


    /**
     * MyListAdapterBatiment
     * @param context
     * @param batimentList
     * @param maintitle
     */
    public MyListAdapterBatiment(@NonNull Context context, List<Batiment> batimentList, String[] maintitle) {
        super(context, R.layout.list_batiment, maintitle );

        this.context = (Activity) context;

        this.batimentList = batimentList;

    }


    /**
     * chagnerList permet de changer de liste
     * @param b
     */
    public void changerList(List<Batiment> b){
        this.batimentList = b;
    }


    /**
     * GetView
     * @param position
     * @param view
     * @param parent
     * @return
     */
    public View getView(int position, View view, ViewGroup parent) {

        //Log.i("MyListAdapter", "--------------------------------------------------------------------------- _________"+position);

        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.list_batiment, null, true);

        TextView titleText = (TextView) rowView.findViewById(R.id.title);
        //ImageView imageView = (ImageView) rowView.findViewById(R.id.icon);
        TextView subtitleText = (TextView) rowView.findViewById(R.id.subtitle);

        try{
            titleText.setText(batimentList.get(position).getNom());
            //imageView.setImageResource(imgid[position]);
            subtitleText.setText(batimentList.get(position).getDescription());
        } catch ( IndexOutOfBoundsException e) {
            Log.i("MyListAdapter", "list array");

        }

        return rowView;
    }


}
