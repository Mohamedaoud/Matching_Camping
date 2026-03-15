package com.example.gestion_matchingcamp.entities;

import android.content.Context;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.gestion_matchingcamp.glide.Glide;
import com.example.gestion_matchingcamp.placeholderview.SwipePlaceHolderView;
import com.example.gestion_matchingcamp.placeholderview.annotations.Layout;
import com.example.gestion_matchingcamp.placeholderview.annotations.Resolve;
import com.example.gestion_matchingcamp.placeholderview.annotations.View;
import com.example.gestion_matchingcamp.placeholderview.annotations.swipe.SwipeCancelState;
import com.example.gestion_matchingcamp.placeholderview.annotations.swipe.SwipeIn;
import com.example.gestion_matchingcamp.placeholderview.annotations.swipe.SwipeInState;
import com.example.gestion_matchingcamp.placeholderview.annotations.swipe.SwipeOut;
import com.example.gestion_matchingcamp.placeholderview.annotations.swipe.SwipeOutState;

@Layout(R.layout.adapter_tinder_card)
public class Card {
    @View(R.id.profileImageView)
    private ImageView profileImageView;

    @View(R.id.nameAgeTxt)
    private TextView nameAgeTxt;

    @View(R.id.locationNameTxt)
    private TextView locationNameTxt;

    private Profile mProfile;
    private Context mContext;
    private SwipePlaceHolderView mSwipeView;

    public Card(Context context, Profile profile, SwipePlaceHolderView swipeView) {
        mContext = context;
        mProfile = profile;
        mSwipeView = swipeView;
    }

    @Resolve
    private void onResolved(){
        Glide.with(mContext).load(mProfile.getImageUrl()).into(profileImageView);
        nameAgeTxt.setText(mProfile.getName() + ", " + mProfile.getAge());
        locationNameTxt.setText(mProfile.getLocation());
    }

    @SwipeOut
    private void onSwipedOut(){
        Log.d("EVENT", "onSwipedOut");
        mSwipeView.addView(this);
    }

    @SwipeCancelState
    private void onSwipeCancelState(){
        Log.d("EVENT", "onSwipeCancelState");
    }

    @SwipeIn
    private void onSwipeIn(){
        Log.d("EVENT", "onSwipedIn");
    }

    @SwipeInState
    private void onSwipeInState(){
        Log.d("EVENT", "onSwipeInState");
    }

    @SwipeOutState
    private void onSwipeOutState(){
        Log.d("EVENT", "onSwipeOutState");
    }
}
