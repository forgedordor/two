package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import com.google.android.setupcompat.internal.TemplateLayout;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efuf implements efsy {
    public final TemplateLayout a;
    private final int b;
    private final ImageView.ScaleType c;
    private final Context d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public efuf(TemplateLayout templateLayout, AttributeSet attributeSet, int i) {
        ImageView imageViewB;
        ImageView imageViewB2;
        this.a = templateLayout;
        Context context = templateLayout.getContext();
        this.d = context;
        ImageView imageViewB3 = b();
        if (imageViewB3 != null) {
            this.b = imageViewB3.getLayoutParams().height;
            this.c = imageViewB3.getScaleType();
        } else {
            this.b = 0;
            this.c = null;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eftq.j, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            imageViewB = b();
            if (imageViewB != null) {
                imageViewB.setImageResource(resourceId);
                if (efsj.r(context)) {
                    imageViewB.setVisibility(resourceId != 0 ? 0 : 4);
                } else {
                    imageViewB.setVisibility(resourceId != 0 ? 0 : 8);
                }
                int visibility = imageViewB.getVisibility();
                if (a() != null) {
                    a().setVisibility(visibility);
                }
            }
        } else if (efsj.r(context)) {
            resourceId = 0;
            imageViewB = b();
            if (imageViewB != null) {
            }
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        ImageView imageViewB4 = b();
        if (imageViewB4 != null) {
            ViewGroup.LayoutParams layoutParams = imageViewB4.getLayoutParams();
            layoutParams.height = z ? imageViewB4.getMaxHeight() : this.b;
            imageViewB4.setLayoutParams(layoutParams);
            imageViewB4.setScaleType(z ? ImageView.ScaleType.FIT_CENTER : this.c);
        }
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        if (color != 0 && (imageViewB2 = b()) != null) {
            imageViewB2.setColorFilter(color);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FrameLayout a() {
        return (FrameLayout) this.a.g(R.id.sud_layout_icon_container);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ImageView b() {
        return (ImageView) this.a.g(R.id.sud_layout_icon);
    }
}
