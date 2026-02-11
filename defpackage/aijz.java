package defpackage;

import android.database.Cursor;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aijz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/analytics/AnalyticsDatabaseOperations");
    private final cogw b;
    private final fcsu c;
    private final aika d;
    private final aixq e;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aijz(cogw cogwVar, fcsu fcsuVar, aika aikaVar, aixq aixqVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.b = cogwVar;
        this.c = fcsuVar;
        this.d = aikaVar;
        this.e = aixqVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(long j) {
        long epochMilli = this.b.f().toEpochMilli() - j;
        String[] strArr = botm.a;
        bopp boppVar = botm.c;
        bopq bopqVar = boppVar.f;
        bran branVar = MessagesTable.c;
        return (int) ((dqsy) this.c.b()).d(String.format("%s LEFT JOIN %s ON %s=%s", "conversations", "messages", bopqVar, branVar.a), String.format("%s = ? AND %s > ?", boppVar.O, branVar.i), new String[]{Integer.toString(2), Long.toString(epochMilli)});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b(long j) throws Throwable {
        Cursor cursorQuery;
        cqaz.h();
        long epochMilli = this.b.f().toEpochMilli() - j;
        String[] strArr = botm.a;
        bopp boppVar = botm.c;
        bopq bopqVar = boppVar.f;
        bran branVar = MessagesTable.c;
        String str = String.format("%s LEFT JOIN %s ON %s=%s", "conversations", "messages", bopqVar, branVar.a);
        bopq bopqVar2 = boppVar.O;
        brao braoVar = branVar.i;
        bopq bopqVar3 = boppVar.y;
        try {
            cursorQuery = ((dqsy) this.c.b()).h().query(str, new String[]{bopqVar3.toString()}, String.format("%s = ? AND %s > ? and %s IS NOT NULL and %s != ''", bopqVar2, braoVar, bopqVar3, bopqVar3), new String[]{Integer.toString(0), Long.toString(epochMilli)}, null, null, null);
            int i = 0;
            while (cursorQuery.moveToNext()) {
                try {
                    if (alwh.k(cursorQuery.getString(0))) {
                        i++;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return i;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(long j) {
        long epochMilli = this.b.f().toEpochMilli() - j;
        int[] iArrDn = MessageData.dn();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.toString(3));
        arrayList.add(Long.toString(-1L));
        arrayList.add(Long.toString(epochMilli));
        for (int i = 0; i < 5; i++) {
            arrayList.add(Integer.toString(iArrDn[i]));
        }
        StringBuilder sb = new StringBuilder();
        bran branVar = MessagesTable.c;
        sb.append(branVar.j);
        sb.append(" = ? AND ");
        sb.append(branVar.I);
        sb.append(" != ? AND ");
        sb.append(branVar.g);
        sb.append(" > ? AND (");
        for (int i2 = 0; i2 < 5; i2++) {
            if (i2 > 0) {
                sb.append(" OR ");
            }
            sb.append(branVar.k);
            sb.append(" = ?");
        }
        sb.append(")");
        return (int) ((dqsy) this.c.b()).d("messages", sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgp d(long j) throws Throwable {
        Cursor cursorQuery;
        HashMap map = new HashMap();
        long epochMilli = this.b.f().toEpochMilli() - j;
        String[] strArr = botm.a;
        bopp boppVar = botm.c;
        bopq bopqVar = boppVar.y;
        brzh brzhVar = ParticipantsTable.c;
        try {
            cursorQuery = ((dqsy) this.c.b()).h().query(String.format("%s LEFT JOIN %s ON %s=%s", "conversations", "participants", bopqVar, brzhVar.f), new String[]{bopqVar.toString(), brzhVar.v.toString()}, String.format("%s = 1 AND %s > ?", boppVar.R, boppVar.S), new String[]{Long.toString(epochMilli)}, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        ((ekrd) ((ekrd) a.j()).h("com/google/android/apps/messaging/shared/analytics/AnalyticsDatabaseOperations", "getRbmBotsFromInteractiveRbmConversations", 157, "AnalyticsDatabaseOperations.java")).q("null in PARTICIPANT_NORMALIZED_DESTINATION for RBM bot");
                    } else {
                        if (map.put(string, Boolean.valueOf(cursorQuery.getInt(1) == 1)) != null) {
                            ((ekrd) ((ekrd) a.j()).h("com/google/android/apps/messaging/shared/analytics/AnalyticsDatabaseOperations", "getRbmBotsFromInteractiveRbmConversations", 163, "AnalyticsDatabaseOperations.java")).t("Duplicated conversation found with %s", cqcv.b(string));
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return ekgp.j(map);
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x040b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0410  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final elki e(ConversationIdType conversationIdType) throws Throwable {
        String str;
        Cursor cursor;
        Cursor cursorE;
        elki elkiVar;
        String string;
        String string2;
        String string3;
        String string4;
        bopq bopqVar;
        String string5;
        String string6;
        aijz aijzVar;
        List listK;
        ParticipantsTable.BindData bindDataA;
        cqaz.h();
        String[] strArr = {Integer.toString(1), Integer.toString(25), "text/plain", "text/plain", conversationIdType.a(), conversationIdType.a()};
        dqsy dqsyVar = (dqsy) this.c.b();
        try {
            try {
                bopp boppVar = botm.c;
                string = boppVar.y.toString();
                string2 = boppVar.q.toString();
                string3 = boppVar.D.toString();
                string4 = boppVar.O.toString();
                bopqVar = boppVar.a;
                str = "AnalyticsDatabaseOperations.java";
                try {
                    string5 = bopqVar.toString();
                    string6 = boppVar.p.toString();
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
                str = "AnalyticsDatabaseOperations.java";
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bran branVar = MessagesTable.c;
            brao braoVar = branVar.a;
            String string7 = braoVar.toString();
            brao braoVar2 = branVar.b;
            String string8 = braoVar2.toString();
            String string9 = branVar.k.toString();
            bsgr bsgrVar = PartsTable.d;
            bsgs bsgsVar = bsgrVar.f;
            String string10 = bsgsVar.toString();
            String string11 = bsgsVar.toString();
            String string12 = bsgrVar.c.toString();
            brao braoVar3 = branVar.c;
            cursorE = dqsyVar.e("SELECT " + string + "," + string2 + "," + string3 + ",COUNT(message_id)," + string4 + ",COALESCE(SUM(sms_message_size),0),COUNT(message_id)-COUNT(sms_message_size),COUNT(is_outgoing),COALESCE(MAX(other_participant_id),-1),COALESCE(SUM(text_char_count),0),COUNT(CASE WHEN message_protocol=3 THEN 1 ELSE null END),COUNT(CASE WHEN message_protocol=3 AND sms_message_size is not null THEN 1 ELSE null END),COALESCE(SUM(CASE WHEN message_protocol=3 THEN sms_message_size ELSE null END),0)," + string5 + "," + string6 + " FROM conversations LEFT JOIN (" + ("SELECT " + string7 + " AS message_id," + string8 + ",CASE WHEN " + string9 + " BETWEEN ? AND ? THEN 1 ELSE null END AS is_outgoing,CASE WHEN GROUP_CONCAT(" + string10 + ") = ? THEN null ELSE sms_message_size END AS sms_message_size,CASE WHEN GROUP_CONCAT(" + string11 + ") = ? THEN SUM(LENGTH(" + string12 + ")) ELSE null END AS text_char_count,CASE WHEN " + braoVar3.toString() + " <> " + branVar.y.toString() + " THEN " + braoVar3.toString() + " ELSE -1 END AS other_participant_id," + branVar.j.toString() + " AS message_protocol FROM messages LEFT JOIN parts ON " + braoVar.toString() + "=" + bsgrVar.b.toString() + a.b(braoVar2, " WHERE ", "=?") + " GROUP BY message_id") + ") ON " + bopqVar.toString() + "=conversation_id" + a.b(bopqVar, " WHERE ", "=?") + " GROUP BY " + bopqVar.toString(), strArr);
        } catch (Exception e3) {
            e = e3;
            cursorE = null;
            ((ekrd) ((ekrd) ((ekrd) a.j()).g(e)).h("com/google/android/apps/messaging/shared/analytics/AnalyticsDatabaseOperations", "getConversationStats", 491, str)).q("Failed to fetch conversation stats.");
            if (cursorE != null) {
            }
            elkiVar = null;
            if (elkiVar == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
        try {
            if (cursorE.moveToNext()) {
                elkh elkhVar = (elkh) elki.a.createBuilder();
                int i = 3;
                int i2 = cursorE.getInt(1) > 0 ? 3 : 2;
                elkhVar.copyOnWrite();
                elki elkiVar2 = (elki) elkhVar.instance;
                elkiVar2.e = i2 - 1;
                elkiVar2.b |= 1;
                int i3 = cursorE.getInt(2);
                elkhVar.copyOnWrite();
                elki elkiVar3 = (elki) elkhVar.instance;
                elkiVar3.b |= 8;
                elkiVar3.h = i3;
                int i4 = cursorE.getInt(3);
                elkhVar.copyOnWrite();
                elki elkiVar4 = (elki) elkhVar.instance;
                elkiVar4.b |= 4;
                elkiVar4.g = i4;
                elke elkeVarA = ajhe.a(Integer.valueOf(cursorE.getInt(4)));
                elkhVar.copyOnWrite();
                elki elkiVar5 = (elki) elkhVar.instance;
                elkiVar5.j = elkeVarA.f;
                elkiVar5.b |= 256;
                int i5 = cursorE.getInt(5);
                elkhVar.copyOnWrite();
                elki elkiVar6 = (elki) elkhVar.instance;
                elkiVar6.b |= 8192;
                elkiVar6.o = i5;
                int i6 = cursorE.getInt(6);
                elkhVar.copyOnWrite();
                elki elkiVar7 = (elki) elkhVar.instance;
                elkiVar7.b |= 2048;
                elkiVar7.m = i6;
                int i7 = cursorE.getInt(7) > 0 ? 2 : 3;
                elkhVar.copyOnWrite();
                elki elkiVar8 = (elki) elkhVar.instance;
                elkiVar8.n = i7 - 1;
                elkiVar8.b |= 4096;
                ArrayList arrayList = new ArrayList();
                if (((elki) elkhVar.instance).h == 1) {
                    int i8 = cursorE.getInt(8);
                    if (((elki) elkhVar.instance).g == 0 || i8 < 0) {
                        String strB = ejwk.b(cursorE.getString(0));
                        int i9 = bbbd.a;
                        bindDataA = bbbe.a(strB).a();
                    } else {
                        String string13 = Integer.toString(i8);
                        int i10 = bbbd.a;
                        bindDataA = ParticipantsTable.b(string13);
                        bindDataA.getClass();
                    }
                    arrayList.add(bindDataA);
                    listK = arrayList;
                    aijzVar = this;
                } else {
                    aijzVar = this;
                    try {
                        try {
                            listK = ((bakt) aijzVar.g.b()).K(barn.b(cursorE.getString(13)));
                        } catch (Exception e4) {
                            e = e4;
                            ((ekrd) ((ekrd) ((ekrd) a.j()).g(e)).h("com/google/android/apps/messaging/shared/analytics/AnalyticsDatabaseOperations", "getConversationStats", 491, str)).q("Failed to fetch conversation stats.");
                            if (cursorE != null) {
                                cursorE.close();
                            }
                            elkiVar = null;
                            if (elkiVar == null) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursorE;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (((bvut) aijzVar.f.b()).g() && cursorE.getInt(14) == 1) {
                    elkhVar.copyOnWrite();
                    elki elkiVar9 = (elki) elkhVar.instance;
                    elkiVar9.B = 1;
                    elkiVar9.b |= VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
                }
                List listD = aijzVar.e.d(listK);
                int iF = listD.size() > 1 ? 2 : aixq.f((elns) listD.get(0));
                elkhVar.copyOnWrite();
                elki elkiVar10 = (elki) elkhVar.instance;
                elkiVar10.p = iF - 1;
                elkiVar10.b |= 16384;
                int i11 = cursorE.getInt(9);
                elkhVar.copyOnWrite();
                elki elkiVar11 = (elki) elkhVar.instance;
                elkiVar11.b |= 32768;
                elkiVar11.q = i11;
                int i12 = cursorE.getInt(10);
                elkhVar.copyOnWrite();
                elki elkiVar12 = (elki) elkhVar.instance;
                elkiVar12.b |= 131072;
                elkiVar12.s = i12;
                int i13 = cursorE.getInt(11);
                elkhVar.copyOnWrite();
                elki elkiVar13 = (elki) elkhVar.instance;
                elkiVar13.b |= 262144;
                elkiVar13.t = i13;
                long j = cursorE.getInt(12);
                elkhVar.copyOnWrite();
                elki elkiVar14 = (elki) elkhVar.instance;
                elkiVar14.b |= 524288;
                elkiVar14.u = j;
                long jB = aijzVar.d.b(barn.b(cursorE.getString(13)));
                elkhVar.copyOnWrite();
                elki elkiVar15 = (elki) elkhVar.instance;
                elkiVar15.b |= 65536;
                elkiVar15.r = jB;
                if (listK.isEmpty()) {
                    i = 1;
                } else if (((ParticipantsTable.BindData) listK.get(0)).u() >= 0) {
                    i = 2;
                }
                elkhVar.copyOnWrite();
                elki elkiVar16 = (elki) elkhVar.instance;
                elkiVar16.v = i - 1;
                elkiVar16.b |= 1048576;
                elkhVar.a(listD);
                elkiVar = (elki) elkhVar.build();
            } else {
                elkiVar = null;
            }
            if (cursorE != null) {
                cursorE.close();
            }
        } catch (Exception e5) {
            e = e5;
        } catch (Throwable th4) {
            th = th4;
            cursor = cursorE;
            if (cursor != null) {
            }
            throw th;
        }
        return elkiVar == null ? elki.a : elkiVar;
    }
}
