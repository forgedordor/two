package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.TrafficStats;
import android.net.Uri;
import android.provider.ContactsContract;
import j$.time.Instant;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xib extends fcyz implements fdat {
    int a;
    final /* synthetic */ xij b;
    final /* synthetic */ Uri c;
    final /* synthetic */ dnhn d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xib(fcxy fcxyVar, xij xijVar, Uri uri, dnhn dnhnVar) {
        super(2, fcxyVar);
        this.b = xijVar;
        this.c = uri;
        this.d = dnhnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xib) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
    /* JADX WARN: Type inference failed for: r0v15, types: [ekrd] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v30 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String string;
        Throwable th;
        ?? r0;
        ebsu ebsuVarA;
        bxfu bxfuVarC;
        InputStream inputStreamB;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            xij xijVar = this.b;
            Uri uri = this.c;
            cqiz cqizVar = xijVar.j;
            Cursor cursor = null;
            bxftVar = null;
            bxftVar = null;
            bxft bxftVar = null;
            if (((crma) cqizVar.d.b()).h()) {
                try {
                    Cursor cursorA = new bacf(cqizVar.c, uri, new String[]{"lookup"}, null, null, null).a();
                    if (cursorA != null) {
                        try {
                            string = cursorA.moveToFirst() ? cursorA.getString(0) : null;
                            if (cursorA != null) {
                                cursorA.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorA;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                string = null;
            }
            if (string == null || fdgn.H(string)) {
                ekrw ekrwVarJ = xij.b.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "persistVCardAttachmentToScratchSpace", 288, "ContactsShortcutHandler.kt")).t("Could not find lookupKey for the selected contact uri %s", uri);
            } else {
                ekrw ekrwVarE = xij.b.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "persistVCardAttachmentToScratchSpace", 293, "ContactsShortcutHandler.kt")).t("Persisting selected contact file to scratch space. contactUri %s", uri);
                Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, string);
                try {
                    try {
                        Context context = xijVar.k;
                        ebsuVarA = ebsu.a("com.android.providers.contacts");
                        bxfuVarC = bxlf.c(context);
                    } catch (Throwable th4) {
                        th = th4;
                        r0 = uriWithAppendedPath;
                    }
                    try {
                        if (cqmz.p(uriWithAppendedPath)) {
                            inputStreamB = ebsv.b(bxfuVarC.b, uriWithAppendedPath, ebsuVarA);
                        } else {
                            bxfu.a.r("Cannot retrieve non-local resource.");
                            inputStreamB = null;
                        }
                    } catch (Exception e) {
                        e = e;
                        inputStreamB = null;
                    } catch (Throwable th5) {
                        th = th5;
                        r0 = 0;
                        if (r0 != 0) {
                            try {
                                r0.close();
                            } catch (IOException e2) {
                                bxfu.a.o("error trying to close the inputStream.", e2);
                            }
                        }
                        TrafficStats.clearThreadStatsTag();
                        throw th;
                    }
                    if (inputStreamB != null) {
                        try {
                            long jAvailable = inputStreamB.available();
                            Uri uriD = bxfuVarC.d(inputStreamB, "vcf");
                            bxft bxftVar2 = uriD != null ? new bxft(uriD, jAvailable) : null;
                            try {
                                inputStreamB.close();
                            } catch (IOException e3) {
                                bxfu.a.o("error trying to close the inputStream.", e3);
                            }
                            TrafficStats.clearThreadStatsTag();
                            bxftVar = bxftVar2;
                        } catch (Exception e4) {
                            e = e4;
                            bxfu.a.s("Error while retrieving media.", e);
                            if (inputStreamB != null) {
                                try {
                                    inputStreamB.close();
                                } catch (IOException e5) {
                                    bxfu.a.o("error trying to close the inputStream.", e5);
                                }
                            }
                            TrafficStats.clearThreadStatsTag();
                            if (bxftVar != null) {
                            }
                            return fctx.a;
                        }
                    } else {
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Exception e6) {
                    ekrw ekrwVarI = xij.b.i();
                    ekrwVarI.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ((ekrd) ekrwVarI).g(e6).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler", "persistVCardAttachmentToScratchSpace", 307, "ContactsShortcutHandler.kt")).t("Error while copying vcard to scratch space for lookupKey %s", string);
                }
            }
            if (bxftVar != null) {
                ekrw ekrwVarE2 = xij.b.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ?? r02 = (ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/contacts/ContactsShortcutHandler$addContactAsLocalFileVCard$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 267, "ContactsShortcutHandler.kt");
                Uri uri2 = bxftVar.a;
                r02.t("Attaching selected contact as file. scratchContactUri %s", uri2);
                xij xijVar2 = this.b;
                doig doigVar = xij.c;
                String string2 = uri2.toString();
                string2.getClass();
                String strH = cqmz.h(xijVar2.k, uri2);
                Instant instantNow = Instant.now();
                instantNow.getClass();
                dlto dltoVar = new dlto(doigVar, string2, bxftVar.b, strH, instantNow, xij.d);
                dnhn dnhnVar = this.d;
                this.a = 1;
                if (xijVar2.g.b(dltoVar, dnhnVar, this) == fcylVar) {
                    return fcylVar;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xib xibVar = new xib(fcxyVar, this.b, this.c, this.d);
        xibVar.e = obj;
        return xibVar;
    }
}
