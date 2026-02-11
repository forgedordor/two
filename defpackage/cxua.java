package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.ui.debug.LoadMessagesReceiver;
import java.io.File;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxua extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ LoadMessagesReceiver c;
    final /* synthetic */ File d;
    final /* synthetic */ int e;
    final /* synthetic */ int f;
    final /* synthetic */ boolean g;
    final /* synthetic */ Context h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxua(boolean z, LoadMessagesReceiver loadMessagesReceiver, File file, int i, int i2, boolean z2, Context context, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = loadMessagesReceiver;
        this.d = file;
        this.e = i;
        this.f = i2;
        this.g = z2;
        this.h = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cxua) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r10.i(r1, r2, r3, r9) == r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r3.h(r4, r5, r6, r7, r9) == r0) goto L12;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            if (this.b) {
                LoadMessagesReceiver loadMessagesReceiver = this.c;
                File file = this.d;
                int i2 = this.e;
                int i3 = this.f;
                boolean z = this.g;
                this.a = 1;
            } else {
                LoadMessagesReceiver loadMessagesReceiver2 = this.c;
                int i4 = this.e;
                Context context = this.h;
                boolean z2 = this.g;
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cxua(this.b, this.c, this.d, this.e, this.f, this.g, this.h, fcxyVar);
    }
}
