package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.MediaSearchResult;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dafd extends daew {
    public dacu i;
    public final fcsu j;
    public final dabl k;
    private final daig l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dafd(Context context, fcsu fcsuVar, dabl dablVar, daig daigVar) {
        super(context, context.getResources().getDimensionPixelSize(R.dimen.zero_state_search_photo_corner_radius));
        this.j = fcsuVar;
        this.k = dablVar;
        this.l = daigVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.daew
    public final int F(boolean z) {
        return z ? 6 : 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final /* bridge */ /* synthetic */ wv e(ViewGroup viewGroup, int i) {
        final dafc dafcVar = new dafc(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.zero_state_search_photo_result_item, viewGroup, false));
        dafcVar.s.setOnClickListener(new View.OnClickListener() { // from class: dafb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dafd dafdVar = this.a;
                dafdVar.i.u(new dabq(2, dafcVar.ft()));
                ((dabm) dafdVar.j.b()).e(2);
                dafdVar.k.f(6, 3);
            }
        });
        return dafcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    @Override // defpackage.vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void g(wv wvVar, int i) {
        dafc dafcVar = (dafc) wvVar;
        ImageView imageView = dafcVar.t;
        int iBE = this.e.bE(dafcVar.s);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = iBE;
        layoutParams.height = iBE;
        MediaSearchResult mediaSearchResult = (MediaSearchResult) this.g.get(i);
        imageView.setContentDescription(this.l.a(mediaSearchResult, false));
        boolean zO = mediaSearchResult.o();
        cpdw cpdwVar = dafcVar.u;
        if (cpdwVar.i()) {
            ((ImageView) cpdwVar.b()).setVisibility(true != zO ? 8 : 0);
        } else if (zO) {
            zO = true;
            ((ImageView) cpdwVar.b()).setVisibility(true != zO ? 8 : 0);
        }
        this.a.f(mediaSearchResult.h()).q(this.f.P(iBE)).p(rqi.c(this.h)).v(imageView);
    }
}
