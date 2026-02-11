package defpackage;

import android.view.View;
import android.widget.AdapterView;
import com.google.android.apps.messaging.ui.debug.DebugMmsConfigFragment;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxbd implements AdapterView.OnItemSelectedListener {
    final /* synthetic */ Integer[] a;
    final /* synthetic */ DebugMmsConfigFragment b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxbd(DebugMmsConfigFragment debugMmsConfigFragment, Integer[] numArr) {
        this.a = numArr;
        this.b = debugMmsConfigFragment;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        int iIntValue = this.a[i].intValue();
        DebugMmsConfigFragment debugMmsConfigFragment = this.b;
        debugMmsConfigFragment.c = iIntValue;
        debugMmsConfigFragment.a();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
