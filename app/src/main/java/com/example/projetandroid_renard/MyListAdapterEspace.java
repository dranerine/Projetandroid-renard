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

public class MyListAdapterEspace extends ArrayAdapter<String> {


    private Activity context;
    private List<Espace> espaceList;


    /**
     * MyListAdapterEspace
     * @param context
     * @param espaceList
     * @param maintitle
     */
    public MyListAdapterEspace(@NonNull Context context, List<Espace> espaceList, String[] maintitle) {
        super(context, R.layout.list_batiment, maintitle );

        this.context = (Activity) context;
        this.espaceList = espaceList;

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
        TextView subtitleText = (TextView) rowView.findViewById(R.id.subtitle);

        try{
            titleText.setText(espaceList.get(position).getNom());
            subtitleText.setText(espaceList.get(position).getDescription());
        } catch ( IndexOutOfBoundsException e) {
            Log.i("MyListAdapter", "list array");

        }
        return rowView;
    }


}
