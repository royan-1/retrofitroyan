package com.bmkg.retrofit.utils;

import android.graphics.drawable.PictureDrawable;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.request.target.ImageViewTarget;

public class SvgSoftwareLayerSetter extends ImageViewTarget<PictureDrawable> {

    public SvgSoftwareLayerSetter(ImageView view) {
        super(view);
    }

    @Override
    protected void setResource(PictureDrawable resource) {
        view.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        view.setImageDrawable(resource);
    }
}