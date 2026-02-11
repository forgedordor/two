package com.google.android.apps.messaging.ui.conversation.richcard;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import defpackage.cqaz;
import defpackage.cwov;
import defpackage.cwpf;
import defpackage.cwpg;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class RichCardMediaDownloadOverlayView extends cwov {
    public cwpg a;
    protected final ImageView b;
    private final ProgressBar c;
    private final TextView d;
    private final LinearLayout e;
    private final Drawable f;
    private final Drawable g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RichCardMediaDownloadOverlayView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Drawable drawable = getResources().getDrawable(R.drawable.rich_card_download_progress_background);
        this.f = drawable;
        this.g = getResources().getDrawable(R.drawable.rich_card_download_progress_retry_background);
        inflate(context, R.layout.rich_card_media_download_overlay_view, this);
        this.b = (ImageView) findViewById(R.id.rich_card_media_download_status_icon);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.rich_card_media_download_progress_bar);
        this.c = progressBar;
        this.d = (TextView) findViewById(R.id.rich_card_media_size);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.media_download_container);
        this.e = linearLayout;
        linearLayout.setBackground(drawable);
        progressBar.setMax(100);
        setOnClickListener(new cwpf(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        LinearLayout linearLayout = this.e;
        if (linearLayout.getPaddingStart() == 0 && linearLayout.getPaddingEnd() == 0) {
            return;
        }
        linearLayout.setPaddingRelative(0, linearLayout.getPaddingTop(), 0, linearLayout.getPaddingBottom());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        if (d() == 1 || d() == 5) {
            setVisibility(8);
            return;
        }
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        setVisibility(0);
        TextView textView = this.d;
        textView.setVisibility(8);
        int iD = d();
        int i = iD - 1;
        if (iD == 0) {
            throw null;
        }
        if (i == 0) {
            setVisibility(8);
        } else if (i == 1) {
            this.b.setImageResource(R.drawable.quantum_gm_ic_file_download_white_24);
            this.e.setBackground(this.f);
            this.a.i();
            textView.setText("");
            textView.setVisibility(8);
            e();
        } else if (i == 2) {
            this.b.setImageResource(R.drawable.ic_cancel_small_light);
            this.e.setBackground(this.f);
            e();
        } else if (i == 3) {
            this.b.setImageResource(R.drawable.quantum_gm_ic_autorenew_white_24);
            this.e.setBackground(this.g);
            e();
        } else if (i == 4) {
        }
        int iD2 = d();
        int i2 = iD2 - 1;
        if (iD2 == 0) {
            throw null;
        }
        if (i2 == 0) {
            setContentDescription("");
        } else if (i2 == 1) {
            setContentDescription(getResources().getString(R.string.message_status_download));
        } else if (i2 == 2) {
            setContentDescription(getResources().getString(R.string.stop_download_description));
        } else if (i2 != 3) {
            if (i2 == 4) {
            }
        }
        if (d() != 3) {
            this.c.setVisibility(4);
            return;
        }
        int iH = this.a.h();
        if (iH < 0) {
            this.c.setIndeterminate(true);
        } else {
            ProgressBar progressBar = this.c;
            progressBar.setIndeterminate(false);
            progressBar.setProgress(iH, true);
        }
        this.c.setVisibility(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        cwpg cwpgVar = this.a;
        if (cwpgVar != null) {
            return cwpgVar.m();
        }
        cqaz.c("A download status was requested but the RichCardMediaTransferHost has not been set for this view.");
        return 5;
    }
}
