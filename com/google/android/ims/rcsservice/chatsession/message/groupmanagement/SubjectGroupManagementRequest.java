package com.google.android.ims.rcsservice.chatsession.message.groupmanagement;

import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.dhlf;
import defpackage.ejwl;
import j$.util.Optional;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class SubjectGroupManagementRequest extends GroupManagementRequest {
    public static final GroupManagementRequest.Target TARGET = GroupManagementRequest.Target.SUBJECT;
    private final GroupManagementRequest.Action action;
    private final Optional<String> subject;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private SubjectGroupManagementRequest(GroupManagementRequest.Action action) {
        this.action = action;
        this.subject = Optional.empty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SubjectGroupManagementRequest createSubjectDeleteData() {
        return new SubjectGroupManagementRequest(GroupManagementRequest.Action.DELETE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SubjectGroupManagementRequest createSubjectSetData(String str) {
        ejwl.a(str != null);
        return new SubjectGroupManagementRequest(GroupManagementRequest.Action.SET, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static SubjectGroupManagementRequest deserializeRequest(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int iNextTag = xmlPullParser.nextTag();
        String namespace = xmlPullParser.getNamespace();
        String name = xmlPullParser.getName();
        GroupManagementRequest.Action actionFromString = null;
        String strNextText = null;
        while (true) {
            if (iNextTag == 3 && name.equals(GroupManagementRequest.XML_TAG)) {
                break;
            }
            if (CpmGroupManagement.NAMESPACE.equals(namespace)) {
                if (name.equals(GroupManagementRequest.ACTION_TAG)) {
                    actionFromString = GroupManagementRequest.Action.fromString(xmlPullParser.nextText());
                } else if (name.equals(GroupManagementRequest.DATA_TAG)) {
                    int iNextTag2 = xmlPullParser.nextTag();
                    String namespace2 = xmlPullParser.getNamespace();
                    String name2 = xmlPullParser.getName();
                    if (iNextTag2 != 3 && CpmGroupManagement.NAMESPACE.equals(namespace2) && name2.equals(TARGET.getElementTag())) {
                        strNextText = xmlPullParser.nextText();
                    }
                    xmlPullParser.nextTag();
                }
            }
            if (xmlPullParser.getEventType() == 2) {
                dhlf.e(xmlPullParser);
            }
            iNextTag = xmlPullParser.nextTag();
            namespace = xmlPullParser.getNamespace();
            name = xmlPullParser.getName();
        }
        if (actionFromString != null && actionFromString.equals(GroupManagementRequest.Action.SET) && strNextText != null) {
            return new SubjectGroupManagementRequest(actionFromString, strNextText);
        }
        if (actionFromString == null || !actionFromString.equals(GroupManagementRequest.Action.DELETE)) {
            throw new IllegalArgumentException(String.format("Unsupported subject request; action: %s, subject present: %b", actionFromString, Boolean.valueOf(strNextText != null)));
        }
        return new SubjectGroupManagementRequest(actionFromString);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest
    public GroupManagementRequest.Action getAction() {
        return this.action;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Optional<String> getSubject() {
        return this.subject;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest
    public GroupManagementRequest.Target getTarget() {
        return TARGET;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest
    public void serializeData(XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
        ejwl.m(shouldSerializeData(), "Call to serializeData(XmlSerializer) when shouldSerializeData() returns false!");
        xmlSerializer.text(this.subject.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest
    public boolean shouldSerializeData() {
        return !GroupManagementRequest.Action.DELETE.equals(this.action);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private SubjectGroupManagementRequest(GroupManagementRequest.Action action, String str) {
        this.action = action;
        this.subject = Optional.of(str);
    }
}
