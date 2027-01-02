class Solution {
public:
    ListNode* rotateRight(ListNode* head, int k) {
        if (head == nullptr || head->next == nullptr || k == 0) {
            return head;
        }

        int length = 1;
        ListNode* tail = head;
        while (tail->next != nullptr) {
            tail = tail->next;
            ++length;
        }

        k %= length;
        if (k == 0) {
            return head;
        }

        ListNode* newTail = head;
        for (int i = 0; i < length - k - 1; ++i) {
            newTail = newTail->next;
        }

        ListNode* newHead = newTail->next;
        newTail->next = nullptr;
        tail->next = head;

        return newHead;
    }
};

// runtime - 0ms
class Solution {
public:
    ListNode* rotateRight(ListNode* head, int k) {
        if(head==NULL) return head;
        int n=0;
             ListNode* curr=head;
             ListNode* last=NULL;
             while(curr!=NULL){
                n++;
                last=curr;
                curr=curr->next;
             }   
        k=k%n;
        int count=1;
        ListNode* present=head;
        if(k==0) return head;
        while(count!=n-k){
            count++;
            present=present->next;
        }
        last->next=head;
        ListNode* res;
        res=present->next;
        present->next=NULL;
        return res;
    }
};