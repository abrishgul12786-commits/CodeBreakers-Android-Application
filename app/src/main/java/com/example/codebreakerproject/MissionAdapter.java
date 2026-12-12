
package com.example.codebreakerproject;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MissionAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Mission> missionList;

    public MissionAdapter(Context context, ArrayList<Mission> missionList) {
        this.context = context;
        this.missionList = missionList;
    }

    @Override
    public int getCount() {
        return missionList.size();
    }

    @Override
    public Object getItem(int position) {
        return missionList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {

            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.mission_item, parent, false);

            holder = new ViewHolder();

            holder.missionNumber =
                    convertView.findViewById(R.id.tvMissionNumber);

            holder.missionStatus =
                    convertView.findViewById(R.id.tvMissionStatus);

            holder.missionName =
                    convertView.findViewById(R.id.tvMissionName);

            holder.missionDescription =
                    convertView.findViewById(R.id.tvMissionDescription);

            holder.missionXP =
                    convertView.findViewById(R.id.tvMissionXP);

            holder.missionMenu =
                    convertView.findViewById(R.id.btnMissionMenu);

            convertView.setTag(holder);

        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Mission mission = missionList.get(position);

        holder.missionNumber.setText(
                "MISSION 0" + mission.getMissionNumber()
        );

        holder.missionName.setText(mission.getMissionName());

        holder.missionDescription.setText(
                mission.getMissionDescription()
        );

        holder.missionXP.setText("+" + mission.getXp() + " XP");

        if (mission.isCompleted()) {

            holder.missionStatus.setText("COMPLETED");
            holder.missionStatus.setTextColor(0xFF00E676);

        } else if (mission.isUnlocked()) {

            holder.missionStatus.setText("UNLOCKED");
            holder.missionStatus.setTextColor(0xFF00E5FF);

        } else {

            holder.missionStatus.setText("LOCKED");
            holder.missionStatus.setTextColor(0xFF9E9E9E);
        }

        // Popup Menu
        holder.missionMenu.setOnClickListener(v -> {

            PopupMenu popup = new PopupMenu(context, holder.missionMenu);

            popup.getMenu().add("Open Mission");
            popup.getMenu().add("Mission Details");
            popup.getMenu().add("Mission Status");

            popup.setOnMenuItemClickListener(item -> {

                String selected = item.getTitle().toString();

                if (selected.equals("Open Mission")) {

                    if (mission.isUnlocked()) {

                        Intent intent = new Intent(context, LessonActivity.class);

                        intent.putExtra(
                                "missionNumber",
                                mission.getMissionNumber()
                        );

                        context.startActivity(intent);

                    } else {

                        Toast.makeText(
                                context,
                                "Complete the previous mission first!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }

                } else if (selected.equals("Mission Details")) {

                    Toast.makeText(
                            context,
                            mission.getMissionDescription(),
                            Toast.LENGTH_LONG
                    ).show();

                } else if (selected.equals("Mission Status")) {

                    String status;

                    if (mission.isCompleted()) {
                        status = "COMPLETED";
                    } else if (mission.isUnlocked()) {
                        status = "UNLOCKED";
                    } else {
                        status = "LOCKED";
                    }

                    Toast.makeText(
                            context,
                            "Mission Status: " + status,
                            Toast.LENGTH_SHORT
                    ).show();
                }

                return true;
            });

            popup.show();
        });

        return convertView;
    }

    private static class ViewHolder {

        TextView missionNumber;
        TextView missionStatus;
        TextView missionName;
        TextView missionDescription;
        TextView missionXP;
        ImageButton missionMenu;
    }
}
