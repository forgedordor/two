package defpackage;

import android.util.SparseArray;
import com.google.android.libraries.barhopper.Barcode;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cypr implements dekj {
    final /* synthetic */ cypu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cypr(cypu cypuVar) {
        this.a = cypuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        r4.add(r3);
        ((defpackage.cyqg) r0).a(r3);
     */
    @Override // defpackage.dekj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(deki dekiVar) {
        cypu cypuVar = this.a;
        eieh eiehVarC = cypuVar.h.c("QrScanner.receiveDetections", "com/google/android/apps/messaging/ui/ditto/QrScannerFragmentPeer$BarcodeProcessor", "receiveDetections", 264);
        try {
            cypc cypcVar = cypuVar.k;
            SparseArray sparseArray = dekiVar.a;
            int i = 0;
            while (true) {
                if (i >= sparseArray.size()) {
                    break;
                }
                String str = ((Barcode) sparseArray.valueAt(i)).rawValue;
                Set set = ((cyqg) cypcVar).b;
                if (!set.contains(str)) {
                    break;
                } else {
                    i++;
                }
            }
            eiehVarC.close();
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
