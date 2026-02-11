package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final /* synthetic */ class cmxs {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(cmxw cmxwVar, fcxy fcxyVar) throws Throwable {
        cmxt cmxtVar;
        if (fcxyVar instanceof cmxt) {
            cmxtVar = (cmxt) fcxyVar;
            int i = cmxtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmxtVar.b = i - Integer.MIN_VALUE;
            } else {
                cmxtVar = new cmxt(cmxwVar, fcxyVar);
            }
        }
        Object obj = cmxtVar.a;
        Object obj2 = fcyl.a;
        int i2 = cmxtVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            cmxtVar.b = 1;
            obj = ((cufe) cmxwVar).b;
            if (obj == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return Boolean.valueOf(obj == null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(cmxw cmxwVar, fcxy fcxyVar) throws Throwable {
        cmxu cmxuVar;
        String strS;
        if (fcxyVar instanceof cmxu) {
            cmxuVar = (cmxu) fcxyVar;
            int i = cmxuVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmxuVar.b = i - Integer.MIN_VALUE;
            } else {
                cmxuVar = new cmxu(cmxwVar, fcxyVar);
            }
        }
        Object obj = cmxuVar.a;
        Object obj2 = fcyl.a;
        int i2 = cmxuVar.b;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(obj);
            cmxuVar.b = 1;
            obj = ((cufe) cmxwVar).b;
            if (obj == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
        if (bindData == null || ((strS = bindData.S()) != null && strS.length() != 0)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(cmxw cmxwVar, fcxy fcxyVar) throws Throwable {
        cmxv cmxvVar;
        if (fcxyVar instanceof cmxv) {
            cmxvVar = (cmxv) fcxyVar;
            int i = cmxvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmxvVar.b = i - Integer.MIN_VALUE;
            } else {
                cmxvVar = new cmxv(cmxwVar, fcxyVar);
            }
        }
        Object obj = cmxvVar.a;
        Object obj2 = fcyl.a;
        int i2 = cmxvVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            cmxvVar.b = 1;
            obj = ((cufe) cmxwVar).b;
            if (obj == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
        return Boolean.valueOf(bindData != null ? bindData.aa() : false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object d() {
        return true;
    }
}
