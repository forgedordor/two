package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.ims.rcsservice.group.GroupInfo;
import com.google.android.ims.rcsservice.locationsharing.LocationInformation;
import com.google.android.ims.rcsservice.locationsharing.LocationSharingResult;
import com.google.android.ims.util.Content;
import com.google.android.ims.util.common.RcsIntents;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpu implements dstu, dgin {
    public final Context a;
    public final dexn b;
    public final dhdy c;
    final dfhz d;
    private final Map e = new HashMap();
    private final dgyu f;
    private final dhgr g;
    private final dhgz h;
    private final dfpv i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfpu(Context context, dgyu dgyuVar, dhgr dhgrVar, dexn dexnVar, dhgz dhgzVar, dhdy dhdyVar, dfpv dfpvVar) {
        this.a = context;
        this.f = dgyuVar;
        this.g = dhgrVar;
        this.b = dexnVar;
        this.h = dhgzVar;
        this.c = dhdyVar;
        this.i = dfpvVar;
        dfhz dfhzVar = new dfhz() { // from class: dfpt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00cf A[Catch: IOException -> 0x01a4, TryCatch #1 {IOException -> 0x01a4, blocks: (B:24:0x00a9, B:27:0x00b6, B:28:0x00bc, B:30:0x00cb, B:32:0x00cf, B:33:0x00d1, B:35:0x00dc, B:38:0x00e3, B:39:0x00e7, B:41:0x00ed, B:45:0x00fd, B:47:0x0101, B:49:0x010d, B:51:0x017e, B:52:0x0183, B:54:0x018b, B:56:0x0191, B:57:0x019c), top: B:68:0x00a9 }] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00dc A[Catch: IOException -> 0x01a4, TryCatch #1 {IOException -> 0x01a4, blocks: (B:24:0x00a9, B:27:0x00b6, B:28:0x00bc, B:30:0x00cb, B:32:0x00cf, B:33:0x00d1, B:35:0x00dc, B:38:0x00e3, B:39:0x00e7, B:41:0x00ed, B:45:0x00fd, B:47:0x0101, B:49:0x010d, B:51:0x017e, B:52:0x0183, B:54:0x018b, B:56:0x0191, B:57:0x019c), top: B:68:0x00a9 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0101 A[Catch: IOException -> 0x01a4, TryCatch #1 {IOException -> 0x01a4, blocks: (B:24:0x00a9, B:27:0x00b6, B:28:0x00bc, B:30:0x00cb, B:32:0x00cf, B:33:0x00d1, B:35:0x00dc, B:38:0x00e3, B:39:0x00e7, B:41:0x00ed, B:45:0x00fd, B:47:0x0101, B:49:0x010d, B:51:0x017e, B:52:0x0183, B:54:0x018b, B:56:0x0191, B:57:0x019c), top: B:68:0x00a9 }] */
            @Override // defpackage.dfhz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(dgyx dgyxVar, long j, String str) throws XmlPullParserException {
                int i;
                int i2;
                dhdx dhdxVar;
                String str2;
                List listB;
                Object next;
                dhlm dhlmVar;
                dhja.c("Received location push from %s via chat session %d", dhiz.USER_ID.c(str), Long.valueOf(j));
                dfpu dfpuVar = this.a;
                byte[] bArr = dgyxVar.f;
                String str3 = dgyxVar.e;
                try {
                    String str4 = dgyxVar.k;
                    dhdx dhdxVarA = dfpuVar.c.a(new ByteArrayInputStream(bArr));
                    LocationInformation locationInformation = new LocationInformation();
                    if (dhdxVarA.a() != null) {
                        dhdz dhdzVarA = dhdxVarA.a();
                        if (dhdzVarA.a() == null || dhdzVarA.a().a().a().size() <= 0) {
                            i = 0;
                            dhdxVar = dhdxVarA;
                            str2 = dhdzVarA.b;
                            if (str2 != null) {
                                locationInformation.a = str2;
                            }
                            listB = dhdxVar.b();
                            int i3 = dhlf.a;
                            if (listB == null || listB.size() == 0) {
                                next = null;
                                dhlmVar = (dhlm) next;
                                if (dhlmVar != null) {
                                    locationInformation.g = new Content(null, dhlmVar.a);
                                }
                            } else {
                                Iterator it = listB.iterator();
                                while (it.hasNext()) {
                                    next = it.next();
                                    if (next.getClass().equals(dhlm.class)) {
                                        break;
                                    }
                                }
                                next = null;
                                dhlmVar = (dhlm) next;
                                if (dhlmVar != null) {
                                }
                            }
                        } else {
                            dhmq dhmqVar = (dhmq) dhdzVarA.a().a().a().get(0);
                            if (dhmqVar instanceof dhmy) {
                                try {
                                    dhna dhnaVar = ((dhmy) dhmqVar).a;
                                    Double dB = dhnaVar.b();
                                    Double dA = dhnaVar.a();
                                    if (dB != null) {
                                        locationInformation.c = dB.doubleValue();
                                    }
                                    if (dA != null) {
                                        locationInformation.d = dA.doubleValue();
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    i2 = 0;
                                    dhja.i(e, "Unable to parse location push message", new Object[i2]);
                                    return;
                                }
                            } else {
                                if (dhmqVar instanceof dhmk) {
                                    dhmk dhmkVar = (dhmk) dhmqVar;
                                    Double dB2 = dhmkVar.a.b();
                                    Double dA2 = dhmkVar.a.a();
                                    if (dB2 != null) {
                                        i = 0;
                                        dhdxVar = dhdxVarA;
                                        try {
                                            locationInformation.c = dB2.doubleValue();
                                        } catch (IOException e2) {
                                            e = e2;
                                            i2 = i;
                                            dhja.i(e, "Unable to parse location push message", new Object[i2]);
                                            return;
                                        }
                                    } else {
                                        i = 0;
                                        dhdxVar = dhdxVarA;
                                    }
                                    if (dA2 != null) {
                                        locationInformation.d = dA2.doubleValue();
                                    }
                                    locationInformation.e = dhmkVar.b.a.doubleValue();
                                }
                                str2 = dhdzVarA.b;
                                if (str2 != null) {
                                }
                                listB = dhdxVar.b();
                                int i32 = dhlf.a;
                                if (listB == null) {
                                    next = null;
                                    dhlmVar = (dhlm) next;
                                    if (dhlmVar != null) {
                                    }
                                }
                            }
                            i = 0;
                            dhdxVar = dhdxVarA;
                            str2 = dhdzVarA.b;
                            if (str2 != null) {
                            }
                            listB = dhdxVar.b();
                            int i322 = dhlf.a;
                            if (listB == null) {
                            }
                        }
                    } else {
                        i = 0;
                    }
                    Object[] objArr = new Object[1];
                    objArr[i] = dhiz.LOCATION.c(locationInformation.a + " " + locationInformation.b + " " + locationInformation.c + " " + locationInformation.d + " " + locationInformation.e);
                    dhja.c("Received location: %s", objArr);
                    Bundle bundle = new Bundle();
                    Context context2 = dfpuVar.a;
                    bundle.putBoolean(RcsIntents.EXTRA_IS_BLOCKED_USER, dfcq.a(context2, str));
                    bundle.putParcelable(RcsIntents.EXTRA_LOCATION, locationInformation);
                    bundle.putLong("rcs.intent.extra.sessionid", j);
                    bundle.putString(RcsIntents.EXTRA_USER_ID, str);
                    basd.h(bundle, RcsIntents.EXTRA_MESSAGE_ID, basd.a(str4));
                    if (!TextUtils.isEmpty(str3)) {
                        bundle.putString(RcsIntents.EXTRA_REMOTE_INSTANCE, str3);
                    }
                    GroupInfo groupInfoG = dfpuVar.b.g(j);
                    if (groupInfoG != null && !groupInfoG.b()) {
                        bundle.putBoolean(RcsIntents.EXTRA_IS_CONFERENCE, true);
                        bundle.putParcelable(RcsIntents.EXTRA_GROUP_INFO, groupInfoG);
                    }
                    dhjm.c(context2, RcsIntents.ACTION_LOCATION_RECEIVED, bundle, dhjl.IMS_LOCATION_SHARING_PROVIDER);
                } catch (IOException e3) {
                    e = e3;
                    i = 0;
                }
            }
        };
        this.d = dfhzVar;
        dexnVar.w("application/vnd.gsma.rcspushlocation+xml", dfhzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dstu
    public final LocationSharingResult a(long j, String str, LocationInformation locationInformation, String str2) {
        String str3;
        String strB;
        dhja.c("Pushing location via chat, request ID = %d", Long.valueOf(j));
        try {
            strB = TextUtils.isEmpty(str2) ? dhil.b() : str2;
        } catch (IOException e) {
            e = e;
            str3 = str2;
        }
        try {
            return new LocationSharingResult(j, str, this.b.e(str, b(locationInformation), "application/vnd.gsma.rcspushlocation+xml", strB).getCode(), null, strB);
        } catch (IOException e2) {
            e = e2;
            str3 = strB;
            dhja.i(e, "Error while pushing location information", new Object[0]);
            return new LocationSharingResult(j, str, 1, null, str3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final byte[] b(LocationInformation locationInformation) {
        return this.i.a(this.f.a(), locationInformation);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dstu
    public final long[] c() {
        return dhic.b(this.e.keySet());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dstu
    public final LocationSharingResult[] d(long j, LocationInformation locationInformation, String str) {
        dhja.c("Push location to group via chat, session ID = %d", Long.valueOf(j));
        if (this.g.a(j).isEmpty()) {
            return dfhq.j(9, "Session does not exist or is not a group chat session");
        }
        try {
            String strB = TextUtils.isEmpty(str) ? dhil.b() : str;
            return new LocationSharingResult[]{new LocationSharingResult(this.h.c(), " ", this.b.d(j, strB, "application/vnd.gsma.rcspushlocation+xml", b(locationInformation)).getCode(), null, strB)};
        } catch (IOException e) {
            dhja.i(e, "Error while pushing location information", new Object[0]);
            return dfhq.j(1, e.getMessage());
        }
    }

    @Override // defpackage.dgin
    public final /* synthetic */ void u(dgiq dgiqVar) {
    }
}
