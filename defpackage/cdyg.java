package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdyg extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cdyj d;
    final /* synthetic */ cdyh e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdyg(cdyj cdyjVar, cdyh cdyhVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cdyjVar;
        this.e = cdyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdyg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:10:0x0020) to fix multi-entry loop: BACK_EDGE: B:10:0x0020 -> B:14:0x0030 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0030 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? it;
        Exception e;
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            it = this.d.b.iterator();
        } else if (i == 1 || i == 2) {
            obj3 = this.b;
            obj2 = this.a;
            try {
                fctl.b(obj);
                it = obj2;
            } catch (Exception e2) {
                e = e2;
                obj3.getClass();
                this.a = obj2;
                this.b = null;
                this.c = 3;
                if (this.e.k("Unable to delete local cms attachment file.", (String) obj3, e, this) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            it = this.a;
            fctl.b(obj);
        }
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
            } catch (Exception e3) {
                Object obj4 = it;
                obj3 = str;
                e = e3;
                obj2 = obj4;
                obj3.getClass();
                this.a = obj2;
                this.b = null;
                this.c = 3;
                if (this.e.k("Unable to delete local cms attachment file.", (String) obj3, e, this) != fcylVar) {
                    it = obj2;
                    while (it.hasNext()) {
                    }
                    return cbcw.i();
                }
                return fcylVar;
            }
            Uri uri = Uri.parse(str);
            uri.getClass();
            if (cdyf.a(uri)) {
                String path = uri.getPath();
                path.getClass();
                File file = new File(path);
                if (!file.exists()) {
                    cdyh cdyhVar = this.e;
                    str.getClass();
                    this.a = it;
                    this.b = str;
                    this.c = 2;
                    if (cdyhVar.k("Skipped local cms attachment file deletion (file not present).", str, null, this) == fcylVar) {
                        return fcylVar;
                    }
                } else {
                    if (!file.delete()) {
                        throw new IOException("File.delete returned false");
                    }
                    ekrd ekrdVarA = cdyh.a.a(Level.INFO);
                    ekrdVarA.X(eksq.a, "BugleCmsMedia");
                    ekrdVarA.X(bzmz.k, str);
                    ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/shared/message/delete/DeletePartCmsAttachmentHandler$processPendingWorkItemAsync$1", "invokeSuspend", 81, "DeletePartCmsAttachmentHandler.kt")).q("Deleted local cms attachment file.");
                }
            } else {
                cdyh cdyhVar2 = this.e;
                str.getClass();
                this.a = it;
                this.b = str;
                this.c = 1;
                if (cdyhVar2.k("Invalid content uri for cms attachment deletion.", str, null, this) == fcylVar) {
                    return fcylVar;
                }
            }
        }
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdyg(this.d, this.e, fcxyVar);
    }
}
