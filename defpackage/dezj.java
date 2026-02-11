package defpackage;

import android.text.TextUtils;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.function.Consumer;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dezj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dezn a(byte[] bArr) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr), "utf-8");
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        xmlPullParserNewPullParser.nextTag();
        return dezn.a(xmlPullParserNewPullParser);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dezn b(Optional optional, dezn deznVar, crmx crmxVar) throws dezm {
        int iOrdinal;
        if (optional.isEmpty()) {
            dhja.c("Setting initial conference information", new Object[0]);
            deznVar.e();
            return deznVar;
        }
        dhja.c("Updating conference information", new Object[0]);
        dfak dfakVar = deznVar.d;
        if (dfakVar != null) {
            dhja.c("%d users in update", Integer.valueOf(dfakVar.size()));
        } else {
            dhja.c("No user in update", new Object[0]);
        }
        final dezn deznVar2 = (dezn) optional.get();
        if (TextUtils.isEmpty(deznVar.g)) {
            dhja.q("Invalid conference info. Entity is empty.", new Object[0]);
        } else {
            dfae dfaeVar = deznVar.h;
            dfae dfaeVar2 = dfae.NONE;
            if (dfaeVar == dfaeVar2) {
                dhja.q("Invalid conference info. State is none.", new Object[0]);
            } else if (dfaeVar == dfae.FULL && ((deznVar.d.isEmpty() && deznVar.d.a == dfaeVar2) || !deznVar.d.b() || deznVar.a.isEmpty())) {
                dhja.q("A full conference document MUST at least include the conference description and users child elements.", new Object[0]);
            } else {
                int i = deznVar.i;
                if (dfaeVar != dfae.PARTIAL) {
                    deznVar2.i = i;
                    iOrdinal = dfaeVar.ordinal();
                    if (iOrdinal != 0) {
                        deznVar2.b = deznVar.b;
                        deznVar2.c = deznVar.c;
                        deznVar.a.ifPresent(new Consumer() { // from class: dezl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                dezi deziVar = (dezi) obj;
                                Optional optional2 = deznVar2.a;
                                if (optional2.isEmpty()) {
                                    return;
                                }
                                deziVar.a((dezi) optional2.get());
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        deznVar2.a = deznVar.a;
                        deznVar2.e = deznVar.e;
                        deznVar2.f = deznVar.f;
                        deznVar2.f(deznVar, crmxVar);
                    } else if (iOrdinal == 1 || iOrdinal == 2) {
                        if (deznVar.a.isPresent()) {
                            if (deznVar2.a.isPresent()) {
                                Object obj = deznVar2.a.get();
                                dezi deziVar = (dezi) deznVar.a.get();
                                if (!TextUtils.isEmpty(deziVar.a)) {
                                    ((dezi) obj).a = deziVar.a;
                                }
                                if (deziVar.b.isPresent()) {
                                    dezi deziVar2 = (dezi) obj;
                                    deziVar2.a(deziVar);
                                    deziVar2.b = deziVar.b;
                                    deziVar2.c = deziVar.c;
                                }
                                if (!TextUtils.isEmpty(deziVar.d)) {
                                    ((dezi) obj).d = deziVar.d;
                                }
                                if (!TextUtils.isEmpty(deziVar.e)) {
                                    ((dezi) obj).e = deziVar.e;
                                }
                                if (!deziVar.f.isEmpty() && !deziVar.f.a.equals(dfaeVar2)) {
                                    ((dezi) obj).f = deziVar.f;
                                }
                                if (!deziVar.g.isEmpty() && !deziVar.g.a.equals(dfaeVar2)) {
                                    ((dezi) obj).g = deziVar.g;
                                }
                                int i2 = deziVar.h;
                                if (i2 > 0) {
                                    ((dezi) obj).h = i2;
                                }
                                if (!deziVar.i.isEmpty()) {
                                    ((dezi) obj).i = deziVar.i;
                                }
                            } else {
                                deznVar2.a = deznVar.a;
                                deznVar2.a.get();
                            }
                        }
                        if (deznVar.b.isPresent()) {
                            deznVar2.b = deznVar.b;
                        }
                        if (deznVar.c.isPresent()) {
                            deznVar2.c = deznVar.c;
                        }
                        if (deznVar2.e.isEmpty() && deznVar2.e.a == dfaeVar2) {
                            deznVar2.e = deznVar.e;
                        }
                        if (deznVar2.f.isEmpty() && deznVar2.f.a == dfaeVar2) {
                            deznVar2.f = deznVar.f;
                        }
                        if (!deznVar.d.isEmpty()) {
                            deznVar2.f(deznVar, crmxVar);
                        }
                    } else {
                        dhja.q("Unexpected conference info state %s", dfaeVar);
                    }
                } else {
                    int i3 = deznVar2.i;
                    if (i == i3) {
                        dhja.q("Version identical, skipping conference info update!", new Object[0]);
                    } else {
                        if (i < i3) {
                            throw new dezm(a.z(i, i3, "Cannot update from ", " to ", ". Version of conference info update must not be smaller!"));
                        }
                        if (i - i3 > 1) {
                            throw new dezm(a.z(i, i3, "Cannot update from ", " to ", ". Missing previous update information!"));
                        }
                        deznVar2.i = i;
                        iOrdinal = dfaeVar.ordinal();
                        if (iOrdinal != 0) {
                        }
                    }
                }
            }
        }
        return (dezn) optional.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dezn c(Optional optional, String str, byte[] bArr, crmx crmxVar) throws IOException {
        if (d(str, bArr)) {
            return b(optional, a(bArr), crmxVar);
        }
        throw new IOException("Invalid conference information");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(String str, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            dhja.q("No content in notification", new Object[0]);
            return false;
        }
        if ("application/conference-info+xml".equalsIgnoreCase(str)) {
            return true;
        }
        dhja.q("Content-Type not matching: %s, expecting: %s", str, "application/conference-info+xml");
        return false;
    }
}
