package com.example.arrayadapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class PersonAdapter extends ArrayAdapter<Person> {
    PersonAdapter(Context context, ArrayList<Person> person) {
        super(context, 0, person);
    }

    @Override
    @NonNull
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if(convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.name_view, parent, false);
        }

        TextView fName = convertView.findViewById(R.id.fName);
        TextView role = convertView.findViewById(R.id.role);

        Person person = getItem(position);

        if(person != null) {
            fName.setText(person.name);
            role.setText(person.role);
        }
        return  convertView;
    }
}
