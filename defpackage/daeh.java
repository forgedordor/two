package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daeh extends dadh {
    public static final ruf h;
    public final dabl i;
    private final lvj j;
    private final List k;
    private final fcsu l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        rue rueVar = new rue();
        rueVar.b();
        h = rueVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daeh(Context context, lvj lvjVar, dacu dacuVar, dafl daflVar, fcsu fcsuVar, fcsu fcsuVar2, dabl dablVar, boolean z) {
        super(context, dacuVar, daflVar, fcsuVar, z);
        this.j = lvjVar;
        this.k = new ArrayList();
        this.i = dablVar;
        this.l = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dadh
    protected final wv F(ViewGroup viewGroup) {
        final daeg daegVar = new daeg(this.a, this.j, LayoutInflater.from(viewGroup.getContext()).inflate(true != ((asgw) this.l.b()).a() ? R.layout.zero_state_search_link_result_item_v2 : R.layout.zero_state_search_link_result_item_coolranch, viewGroup, false), new daea());
        daegVar.u.setOnClickListener(new View.OnClickListener() { // from class: dadz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                daeh daehVar = this.a;
                daehVar.d.u(new dabq(4, daegVar.ft() - daehVar.g));
                ((dabm) daehVar.e.b()).e(4);
                daehVar.i.f(6, 5);
            }
        });
        return daegVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dadh
    protected final void G(wv wvVar, int i) {
        ((daeg) wvVar).C((dacq) this.k.get(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0006, B:8:0x001d, B:10:0x0026, B:12:0x0033, B:14:0x0039, B:15:0x0047), top: B:24:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(List list) {
        eieu eieuVarK = eiiy.k("LinksAdapter#updateResults");
        try {
            int i = ((ekoe) list).c;
            H(i);
            int i2 = this.g;
            List list2 = this.k;
            int size = list2.size();
            if (size != 0) {
                if (i != 0) {
                    list2.clear();
                    x(i2, size);
                } else if (size == 0) {
                    list2.addAll(list);
                    w(i2, list2.size());
                } else if (size != i || J()) {
                    list2.clear();
                    list2.addAll(list);
                    p();
                } else {
                    list2.clear();
                    list2.addAll(list);
                    u(i2, list2.size());
                }
            } else if (i != 0) {
                size = 0;
                if (i != 0) {
                }
            }
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final long gH(int i) {
        return Long.parseLong(((dacq) this.k.get(i - this.g)).m());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dadh
    protected final int l() {
        return this.k.size();
    }
}
