package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.DeadObjectException;
import android.provider.BlockedNumberContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cpjo extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cpjp d;
    final /* synthetic */ String e;
    final /* synthetic */ boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpjo(cpjp cpjpVar, String str, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cpjpVar;
        this.e = str;
        this.f = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cpjo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x001b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x001e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0021 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0024 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x0006 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x0018 */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e2, code lost:
    
        if (r1.a(r3, r7, r4, r9) != r0) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVarA;
        Object obj2;
        IllegalArgumentException e;
        eieu eieuVar;
        egrp e2;
        DeadObjectException e3;
        SQLiteException e4;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.c;
        try {
            if (r1 != 0) {
                if (r1 != 1) {
                    obj2 = this.b;
                    eieuVar = this.a;
                } else {
                    obj2 = this.b;
                    eieuVar = this.a;
                }
                try {
                    fctl.b(obj);
                    r1 = eieuVar;
                } catch (SQLiteException e5) {
                    e4 = e5;
                    ((eksl) ((eksl) cpjp.a.i()).g(e4)).q("updateBlockedDestination: inserting dupe?");
                    r1 = eieuVar;
                    eksp ekspVar = cpjp.a;
                    ((cpio) ((cpjp) obj2).f.b()).b();
                    eieuVarA = r1;
                    fczl.a(eieuVarA, null);
                    return fctx.a;
                } catch (DeadObjectException e6) {
                    e3 = e6;
                    ((eksl) ((eksl) cpjp.a.i()).g(e3)).q("updateBlockedDestination: content provider process probably died");
                    r1 = eieuVar;
                    eksp ekspVar2 = cpjp.a;
                    ((cpio) ((cpjp) obj2).f.b()).b();
                    eieuVarA = r1;
                    fczl.a(eieuVarA, null);
                    return fctx.a;
                } catch (egrp e7) {
                    e2 = e7;
                    ((eksl) ((eksl) cpjp.a.i()).g(e2)).q("updateBlockedDestination: failed to reach provider");
                    r1 = eieuVar;
                    eksp ekspVar22 = cpjp.a;
                    ((cpio) ((cpjp) obj2).f.b()).b();
                    eieuVarA = r1;
                    fczl.a(eieuVarA, null);
                    return fctx.a;
                } catch (IllegalArgumentException e8) {
                    e = e8;
                    ((eksl) ((eksl) cpjp.a.i()).g(e)).q("updateBlockedDestination: phone unexpectedly fails CTS and does not properly implement a ContentResolver at content://com.android.blockednumber/blocked");
                    r1 = eieuVar;
                    eksp ekspVar222 = cpjp.a;
                    ((cpio) ((cpjp) obj2).f.b()).b();
                    eieuVarA = r1;
                    fczl.a(eieuVarA, null);
                    return fctx.a;
                }
                eksp ekspVar2222 = cpjp.a;
                ((cpio) ((cpjp) obj2).f.b()).b();
                eieuVarA = r1;
            } else {
                fctl.b(obj);
                cpjp cpjpVar = this.d;
                String str = this.e;
                boolean z = this.f;
                eieuVarA = eiiy.a("DestinationBlocker#updateSystemBlockList");
                try {
                    if (cpjpVar.e.e()) {
                        String strC = cpjpVar.c(str);
                        try {
                            if (z) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.clear();
                                contentValues.put("original_number", strC);
                                contentValues.put("e164_number", str);
                                egqi egqiVar = (egqi) cpjpVar.k.b();
                                Uri uri = BlockedNumberContract.BlockedNumbers.CONTENT_URI;
                                uri.getClass();
                                this.a = eieuVarA;
                                this.b = cpjpVar;
                                this.c = 1;
                                if (egqiVar.b(uri, contentValues, this) != fcylVar) {
                                    obj2 = cpjpVar;
                                    r1 = eieuVarA;
                                }
                                return fcylVar;
                            }
                            if (strC != null) {
                                ParticipantsTable.BindData bindDataD = ((bbca) cpjpVar.c.b()).d(str);
                                String strV = bindDataD != null ? bindDataD.V() : null;
                                boolean zIsEmpty = TextUtils.isEmpty(strV);
                                String strX = zIsEmpty ? "e164_number=? OR original_number=?" : a.x("e164_number=? OR original_number=?", " OR original_number=?");
                                int i = ekgb.d;
                                ekfw ekfwVar = new ekfw();
                                ekfwVar.h(str);
                                ekfwVar.h(strC);
                                if (!zIsEmpty) {
                                    strV.getClass();
                                    ekfwVar.h(strV);
                                }
                                egqi egqiVar2 = (egqi) cpjpVar.k.b();
                                Uri uri2 = BlockedNumberContract.BlockedNumbers.CONTENT_URI;
                                uri2.getClass();
                                ekgb ekgbVarG = ekfwVar.g();
                                ekgbVarG.getClass();
                                String[] strArr = (String[]) ekgbVarG.toArray(new String[0]);
                                this.a = eieuVarA;
                                this.b = cpjpVar;
                                this.c = 2;
                            }
                            obj2 = cpjpVar;
                            r1 = eieuVarA;
                        } catch (SQLiteException e9) {
                            obj2 = cpjpVar;
                            e4 = e9;
                            eieuVar = eieuVarA;
                            ((eksl) ((eksl) cpjp.a.i()).g(e4)).q("updateBlockedDestination: inserting dupe?");
                            r1 = eieuVar;
                            eksp ekspVar22222 = cpjp.a;
                            ((cpio) ((cpjp) obj2).f.b()).b();
                            eieuVarA = r1;
                            fczl.a(eieuVarA, null);
                            return fctx.a;
                        } catch (DeadObjectException e10) {
                            obj2 = cpjpVar;
                            e3 = e10;
                            eieuVar = eieuVarA;
                            ((eksl) ((eksl) cpjp.a.i()).g(e3)).q("updateBlockedDestination: content provider process probably died");
                            r1 = eieuVar;
                            eksp ekspVar222222 = cpjp.a;
                            ((cpio) ((cpjp) obj2).f.b()).b();
                            eieuVarA = r1;
                            fczl.a(eieuVarA, null);
                            return fctx.a;
                        } catch (egrp e11) {
                            obj2 = cpjpVar;
                            e2 = e11;
                            eieuVar = eieuVarA;
                            ((eksl) ((eksl) cpjp.a.i()).g(e2)).q("updateBlockedDestination: failed to reach provider");
                            r1 = eieuVar;
                            eksp ekspVar2222222 = cpjp.a;
                            ((cpio) ((cpjp) obj2).f.b()).b();
                            eieuVarA = r1;
                            fczl.a(eieuVarA, null);
                            return fctx.a;
                        } catch (IllegalArgumentException e12) {
                            obj2 = cpjpVar;
                            e = e12;
                            eieuVar = eieuVarA;
                            ((eksl) ((eksl) cpjp.a.i()).g(e)).q("updateBlockedDestination: phone unexpectedly fails CTS and does not properly implement a ContentResolver at content://com.android.blockednumber/blocked");
                            r1 = eieuVar;
                            eksp ekspVar22222222 = cpjp.a;
                            ((cpio) ((cpjp) obj2).f.b()).b();
                            eieuVarA = r1;
                            fczl.a(eieuVarA, null);
                            return fctx.a;
                        }
                        eksp ekspVar222222222 = cpjp.a;
                        ((cpio) ((cpjp) obj2).f.b()).b();
                        eieuVarA = r1;
                    }
                } catch (Throwable th) {
                    th = th;
                    r1 = eieuVarA;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(r1, th);
                        throw th2;
                    }
                }
            }
            fczl.a(eieuVarA, null);
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cpjo(this.d, this.e, this.f, fcxyVar);
    }
}
