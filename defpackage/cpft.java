package defpackage;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cpft extends fcyz implements fdat {
    int a;
    final /* synthetic */ cpfu b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpft(cpfu cpfuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cpfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cpft) c((fdos) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        if (defpackage.fdor.b(r7, r3, r6) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        if (defpackage.fdor.b(r7, r3, r6) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        return r0;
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
            final fdos fdosVar = (fdos) this.c;
            final cpfu cpfuVar = this.b;
            AccessibilityManager accessibilityManager = cpfuVar.a;
            if (accessibilityManager == null) {
                fdosVar.b(false);
                return fctx.a;
            }
            fdosVar.b(Boolean.valueOf(cpfuVar.a()));
            if (Build.VERSION.SDK_INT >= 33) {
                final AccessibilityManager$AccessibilityServicesStateChangeListener accessibilityManager$AccessibilityServicesStateChangeListener = new AccessibilityManager$AccessibilityServicesStateChangeListener() { // from class: cpfp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager2) {
                        fdosVar.b(Boolean.valueOf(cpfuVar.a()));
                    }
                };
                accessibilityManager.addAccessibilityServicesStateChangeListener(accessibilityManager$AccessibilityServicesStateChangeListener);
                fdae fdaeVar = new fdae() { // from class: cpfq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cpfuVar.a.removeAccessibilityServicesStateChangeListener(accessibilityManager$AccessibilityServicesStateChangeListener);
                        return fctx.a;
                    }
                };
                this.a = 1;
            } else {
                final AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: cpfr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        fdosVar.b(Boolean.valueOf(cpfuVar.a()));
                    }
                };
                accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                fdae fdaeVar2 = new fdae() { // from class: cpfs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cpfuVar.a.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
                        return fctx.a;
                    }
                };
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cpft cpftVar = new cpft(this.b, fcxyVar);
        cpftVar.c = obj;
        return cpftVar;
    }
}
