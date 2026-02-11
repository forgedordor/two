package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtyi extends ejtf {
    final /* synthetic */ dtyj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtyi(dtyj dtyjVar) {
        this.a = dtyjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejtf
    public final /* bridge */ /* synthetic */ void a(Object obj, Throwable th) {
        dtyl dtylVar = (dtyl) obj;
        ((ekrd) ((ekrd) ((ekrd) dtyj.a.i()).g(th)).h("com/google/android/libraries/mdi/download/debug/common/filegroups/MddDebugMainFragmentActionProviderImpl$1", "onFailure", 65, "MddDebugMainFragmentActionProviderImpl.java")).t("MDD Debug Action: %s failed", dtylVar != null ? dtylVar.a() : "UNKNOWN");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    @Override // defpackage.ejtf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void b(Object obj, Object obj2) {
        char c;
        dtyl dtylVar = (dtyl) obj;
        if (dtylVar == null) {
            ((ekrd) ((ekrd) dtyj.a.j()).h("com/google/android/libraries/mdi/download/debug/common/filegroups/MddDebugMainFragmentActionProviderImpl$1", "onSuccess", 43, "MddDebugMainFragmentActionProviderImpl.java")).q("MDD Debug Action completed, but no ActionInfo was given. No additional operation will be performed");
            return;
        }
        ((ekrd) ((ekrd) dtyj.a.e()).h("com/google/android/libraries/mdi/download/debug/common/filegroups/MddDebugMainFragmentActionProviderImpl$1", "onSuccess", 48, "MddDebugMainFragmentActionProviderImpl.java")).t("MDD Debug Action succeeded: %s", dtylVar);
        String strA = dtylVar.a();
        int iHashCode = strA.hashCode();
        if (iHashCode != -1460314357) {
            if (iHashCode != -882694556) {
                c = (iHashCode == 1160160022 && strA.equals("MDD.DEBUG.REFRESH_ACTION")) ? (char) 1 : (char) 65535;
            } else if (strA.equals("MDD.DEBUG.CLEAR_ACTION")) {
                c = 0;
            }
        } else if (strA.equals("MDD.DEBUG.TRIGGER_MDD_ACTION")) {
            c = 2;
        }
        if (c == 0 || c == 1 || c == 2) {
            dtxr dtxrVar = (dtxr) this.a.b.I().g(R.id.file_group_list_container);
            dtxy dtxyVarA = dtxrVar != null ? dtxrVar.a() : null;
            if (dtxyVarA != null) {
                dtxyVarA.a.b();
            }
        }
    }
}
