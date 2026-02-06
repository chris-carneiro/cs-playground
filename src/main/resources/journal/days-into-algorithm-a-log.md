<!--
    A dev's journal  © 2025 by Chris Carneiro is licensed under Creative Commons Attribution-NonCommercial 4.0 International. To view a copy of this license, visit https://creativecommons.org/licenses/by-nc/4.0/ -->


# Days into Algorithms - A Log

### Day 5-7: Basic Algorithms & Problem Interpretation
- **Morning** (30 min): Learn about time complexity (Big O notation)
- **Afternoon** (60 min): Solve 3 problems

- Problem 1: FizzBuzz
    - When I started, I thought it was going to be more difficult than that. I had a bad memory about this. I remember
      trying to solve this problem during one of my many wandering sessions on the Internet. Looking into Kata. It felt
      much more easier this time.
        - Starting with a simple test, implement the Fizz case first, adding one simple condition. When you see it
          working it makes you confident and forget about the code itself. "It's not perfect... But the point is to
          solve the problem, not code a perfect professional app" Saying to myself.
        - Onto the Buzz case, same test, but updated the input to include the new case. Pretty straigthforward, just
          added another condition
        - Third case a little bit trickier, since it's both cases at the same time, I repeated the method "adding
          another simple condition will do it"; Nope, this time combining both conditions is not enough, the order in
          the code is important.

Overall I thought it was pretty easy, I was glad! :)

- Problem 2: Check if a string is a palindrome
    - I dreaded this problem even more that FizzBuzz, I remembered the time I was in college learning about Algorithm
      for the first time. This problem is one of the first they teach you when you learn about arrays I reckon.
    - I used another approached suggested by Claude.
      I'm trying to get used to ask questions to clarify what's expected. So I pretended Claude was the recruiter and I
      asked: "Do you mind If I use TDD ?". He gave many Assertions which made me realise, that I usually don't do
      this... I always thought I was doing TDD haha... I don't know if this is following the practice by the book or
      not. But, It proved tremendously efficient! Why?
      Just by adding all the assertions, the simplest solution covered almost all of them! Which is the point of doing
      TDD right ? But.. I guess I never had that experience before with all my years practicing tests, this one made me
      click. Before that, I would think the problem and get deep down overthinking patterns, confuse myself in a blink,
      and take much more time to solve this easy problem. This makes me realise that this program reveals much more
      about myself than just my technical weaknesses. I feel I'm learning to unlearn what made to doubt myself (Yoda
      already tried to warn us...)
    - After the first green case I just need to ignore none alphanumeric characters and lower case the string. And Done!

- Problem 3: Calculate factorial (iterative approach)
    - This problem I don't recall I dreaded so much, after the previous experience with the palindrome, I was feeling
      much more confident. So I went on and started again with one test and a few assertions. It went pretty smoothly,
      besides the very big values.
    - I learned that !13 exceeds Integer.MAX_VALUE and that !21 exceeds the Long.MAX_VALUE.

Conclusion of the day:

- TDD by assertions works really well in my case
- Simple solutions are not so bad in the end...
- Taking more breaks is better! Tomato method power!
- Don't be scared of failing, tests are here to make you confident.
- I spent a lot of time trying to crack binary search which drained me. I should have stop after 25 min.

## Week 2: Core Problem Solving
**Focus**: Common algorithm patterns, linked lists, stacks & queues

### Day 8: Two-Pointer Technique
  - Problem 1: Find if array has a pair with given sum
    - After reading about this technique, I had binary search in mind, which turned out not to be such a good thing. But coming back on that later.. As usual, I started with a test and several assertions covering some edge cases. Started to write the code, I wanted to start simple and just go green. The simplest thing that came to my mind was nested loops, which, does not satisty the requirements of the statement. Anyhow, I thought, it would be a great candidate for performance Benchmark. First implementation done. Now onto the real solution using the two pointers technique..
    - As I mentionned, the day before I studied binary search and got stuck on the understanding some of it. So.. My brain focused on trying to implement it even though it is not suitable for this problem... I was trying to remember the implementation and wasn't really thinking on finding 'my own' solution that would statisfy the requirements. As I began to feel stuck and overthinking it.. I thought.. this won't do it, let's start fresh.. It somewhat paid off.. I came up with another solution with a 'left' and 'right' pointers and a unique 'while' loop. But.. the Time complexity is still O(n2).. The values were indeed still traversed twice. By the way, I learned that it was possible to get O(n2) with only one loop hehe.. Careful I must be :)
    
    
Conclusion of the day
- I feel I learn about how I function and begin to understand why I overthink sometimes.
- Trying to apply a solution blindly is of course a bad idea, even if it's reassuring :)
- Yes, memorizing a solution can help feeling more secure at the t time, but understanding on its own terms is unvaluable.
- I haven't found the solution yet, but I could feel my brain was still working on it in the background during the day, which feels nice :)
- I'm still working on understanding how to properly leverage the sorted nature of the array with the two-pointer technique to achieve O(n) complexity. I want to discover this insight myself rather than being given the solution.

### Day 9: Two-Pointer Technique

  - Problem 2: Remove duplicates from sorted array
    - I started to tackle this problem with a confident mind. I thought I had well understood the technique and the problem and hence was confident I would solve it quickly. No wayyy, I fell into my oldest pattern.. I started as usual, prepared the the test along with the assertions and came up with a working solution pretty quickly. However.. that solution passed all the cases, it didn't implement the "in-place" method required by the statement. So I went on I tried to figure out how to integrate it.. But I failed to understand it at first. I feel I was utterly satisfied by my first solution and so my brain turned into ego mode and decided no to care about other ways to solve the same problem, at least that's my thoery... I scratched my head over 45 min and tried to crack the in-place technique in vain.. I felt frustrated and bitter. And the more I tried, the more I was getting far from learning anything from my session. I was beginning to feel that I was falling into my brain trap. So I decided to take a short break even though I ignored my previous pomodoro break.. which was the first red light. I then decided to "talk" about my frustration and unsuccesful attempt to understanding to Claude, my AI coach.. He (Yes he identifies as he/him) gave me thorough explanations and insights on how to unfold the algorithm without giving out the code.. I specifically asked him not to. After a few minutes reading his explanations, I still couldn't take a step back and crack the code, my ego was just too loud. So.. I gave up.. I asked Claude the solution. I thought "Okay, I'm worn out, let's call it a day." And so I told Claude I would see him the next day.. Before checking out, I decided to comment in the code the part that I wasn't able to figure out by myself.. At this point.. It all went from darkness to light in my head.. Writing down on the spot what I didn't understand, made me click. Here's the comment: 
    ```java  
     // the idea is to leave the uniqueIndex at the last position there was a unique value
    ```
    And that was it.. I just figured it out as I wrote it..

Conclusion of the day

- Don't skip breaks! `darn it!!`
- It's okay to give up when something doesn't click. Sometimes it is actually the key to understanding.
- Your ego is your worst enemy, say that again.
- Get a coach, a mentor, a duck or anything.. they are the master to you salvation.
- Learning algorithms is hard.. don't get tricked by the fact you can understand one of them or the next day you get rekt! Stay humble!
- Practice is key, always, respect the work that smarter people put in to find a solution for you!

### Day 10 Linked Lists
  - Problem 1: Reverse a linked list
    - After reading a little bit about LinkedList, I thought the idea was pretty simple and easy to understand.
        I took about half an hour to read the documentation in the morning, then in the afternoon I started the problem -> Reverse a linked list.
    - I began by asking questions to clarify the statements and know "my enemy". It seems to have become kind of a habit now. Which good and.. dangerous.
    I'm amazed to notice how lazy my brain is, or maybe everyone's brain I don't know.. I asked the usual questions and put up a test and assertions.
    Naively I used the built-in Java linked list, which is 'doubly linked'. I recall thinking "oh right the statements says singly, but it should be a problem. Huuuu".
    - So the first hint I was going the wrong was that the test was harder to setup than usual, I know this is bad omen.. I couldn't figure out how to assert easily the result
    At first I wrote something like: 
    ```java 
        LinkedList<Integer> list = new LinkedList(List.of(4,3,2));

        LinkedList<Integer> expected = new LinkedList(List.of(2,3,4));

       assertIterableEquals(expected, Day10.reverseLinkedList(list));
    ```
    - Yeah.. it smells like fish.. I reread claude requirements and I overlooked one thing.. the reverse method was supposed to return the 'head' node..
    - Giving a quick look at LinkedList implementation, I notice that the internal Node is private, no getter.. hu... stinky this time I knew I wasn't on the right track.
    - So I asked, claude... "hey hummm how can I assert the head node is returned if it is private in java implementation? :D"
    - Claude gently reminded me that I could indeed write my own simple SinglyLinkedList... Huuu nightmare coming up.. It is indeed a common "warm-up" question for interviews..
    Well.. I learned the hard way that I didn't know enough about it, because that exercise when terribly wrong.. I figureratively banged my head on the table.. 
    Every test I tried, were failing. My plan was: - creating the SinglyLinkedList class, and with TDD implement common basic methods:
      - append()
      - prepend()
      - toString()
      - getHead()
    - My first try, I decided to pass an array of integers in the constructor, It was too complicated.. I mean for a first try.. Fail
    - I decided for my assertion to call the contains() method.. which does not exist hu.. Fail..
    - I created a contains() method.. really ? contains before add(), something must be wrong with me.. Fail
    - I created a one value constructor SinglyLinkedList(1) and a add() method easier.. first green.. But it something was off..
  - Anyways I spare the details of that escalation of failed attempts to implement a "simple"  SinglyLinkedList.. I watched myself getting annoyed, angrier and frustrated.. I was again seeing my life as a failure, I was miserable, bitter.. couldn't think straight. I made it complicated by myself "Again" I thought.. The night before I had slept pretty bad so.. I guess I can put this on that but.. It only reveals that, true nature is still here, sleeping when I'm awake and well alive when I'm exhausted.. It shows that I still have a lot to work on myself, deeply.
  - I don't want to simply bury my demons when I'm strong enough, I wanna vanquish them, or tam them or live with them as a strenght, not a source of suffering. I'm still trying to figure it out, and this session proves that I'm yet to have successed.. Work in progress..


### Day 11 Linked Lists
  - Problem 1: Reverse a linked list
    - I couldn't do it by myself. I tried to visual it in my head at first, then take paper, then I used dices and things I could find on my desk as pointers ```prev, current, next```. It's like I'm randomly trying things, I cannot see where I'm going. I know I want to reverse the sequence of numbers, but my theory is that I imagine it iteratively. The treenode mecanism is powerful and smart, but I don't know how to use it. I don't know how to take advantage of it. So after hours trying to implement it without looking at the solution I gave up, and started to work on my login backend project. I thought, maybe my brain will work this out by itself while doing something else. Maybe tomorrow when I wake up (today as of the time of writing) I will have clicked, got a "aha" moment. Spoiler alert, nope..
    - I'm going to try again, for sure, I know the fact that I'm putting pressure on myself makes it worse. I always feel like I have to understand and find a solution as fast as some random metrics I have in my head: "because it's the average" F*** the average, those metrics make people sick. I should not care, who knows how the average person really understands what they "solve". That average means nothing, should mean nothing to me; Because I'm supposed to know myself, know why I'm doing this and how; I want to understand deeply what I'm doing, not just apply some solution that I memorized. So.. I must accept it, It takes more time for me than the average and to hell with the schedule. Today is the 11th day, and I haven't solved the 1st problem yet. It's okay.. I will succeed, I have to. Ego death, I'm coming for you.

### Day 12 Linked Lists
  - Problem 1: Reverse a linked list
    - Nothing new, tried to figure out the algorithm with a paper in the morning. I decided to try only for 1h and then switch project. I feel I'm wasting time if I get stuck all morning. So I resumed working on my backend spring login. Afternoon I did a Thai session, which drained me all the more. Taking it easy.. Or just trying to be gentle with me.. Stress is everywhere these days.

### Day 13 Linked Lists
  - Problem 1: Reverse a linked list
    - Still trying to get an intuitive sense of how the reversal works. I can feel I'm getting there and pushing my understanding further. But, not there yet. I spent 2 pomodoro sessions on it, trying to comment the solution, especially the code that I'm still uncomfortable with. Also, not making up excuses - for the record, something personal came up. Anyhow, still working on it, trying not to lose faith. It's interesting to see how this log content evolved over time though.. each log getting shorter and more shallow than the previous one, as motivation fades..

### Day 14 Linked Lists
  - Problem 1: Reverse a linked list
    - 4th day of trying to force my brain into grasping the underlying technique. I got to a point where, without totally understanding it, I actually memorized the algorithm. Not surprising after reading it so many times and doodling sequences in my notebook. I think, I saw the limit of trying hard, continuing pounding my head with this problem would not do any good anymore. Since I know the solution by heart, my brain would not bother putting in more effort to understanding it.
    - But.. the good side of it is, I started to be able to visualise the sequence moving in my head, which allowed me to see through the code faster. So, even if I haven't fully clicked yet, I'm confident I will the next time I tackle this problem. As I realise all this, I deciced to move on to the next problem, letting go felt kind of good. Claude agreed that moving on and coming back later could be a good approach. He also suggested that I should definitely try again after I complete the 30 days program. Learning through different angles is powerful too.
    
  - Problem 2: Find middle element of a linked list
    - I started this problem feeling weighed down and worn out by the previous one. So I wasn't feeling very confident, nor especially motivated. Claude told me that there was 2 approaches to this problem. The naive and the smarter one. 
    I thought starting easy to build up confident would be the smarter choice in my case, plus it's always good material for performance benchmark. So I went ahead, I solved the problem using the naive double travsering approach pretty easily.
    - I needed to learn about the fast and slow pointers technique, that technique I thought, is so elegant and smart. 
    It actually felt almost intuitive—the fact that the faster pointer runs twice as fast as the slower one made a lot of sense to me. And I thought it to be a great approach to finding the middle of a sequence. I only doubted myself on how the "double next" call. 
    In the end, I solved this one without too much hassle and really appreciated being guided and learn about this beautiful method. I'm glad to have it in my brain's toolkit now!
  - Problem 3: Detect a cycle in a linked list
    - Detecting a cycle in a linked list proved to be a little more cumbersome for me. Why ? because at that time, I didn't fully grasp of the Linked list structure. My limit was, I was looking for an end in the list. "a-ha", when I realised I thought, "Hey but you didn't really understand how it works did you?". So, skeptical at first, that problem brought a whole new dimension to my understanding of the singly linked lists inner workings and structure. It definitely comfort me of my choice of moving on from the first problem. I was happy to complete this 3rd challenge too!

Conclusion of the day:

Oh well... that was quite a journey... I felt kind of desperate at some point and almost felt like I was giving up.
That's a lie, I totally felt I was giving up. I just was miserable thinking to myself I wasn't smart enought to complete the program. All that negativity clouded my mind and killed my motivation. I know that pattern very well, It's just still too powerful inside me right now to just stop it before it takes over me. But, I'm building for defense as I gain insight of my inner feelings and thoughts. I need to continue, and gather more info.. know you enemy right ?
- Anyways, I learned a lot :
  - Moving on to another problem isn't fleeing, it's adapting to a blockage and keep on going forward.
  - Nothing stops me from getting back to that problem later, accept that you don't have to get closure every time.
  - Letting go Isn't surrendering to you weakness, it's accepting the limit of your doing right now, accepting that you need to learn other aspects this time round to being able to prevail later. 
  - Keep your head up, and as always, stay humble.
  - Sabotaging yourself is so easy, remember, behind hardship is always a lesson standing behind, take it or leave it and start over...
  - You can feel frustrated, but don't blame yourself, don't hate yourself, accept and see the limit, then grow around it.
  - Not letting go and accept the limit, will break you, kill your motivation and mood and you will surrender to your ego.. so let it go.. and come back stronger, time is the only limit.
  - The fast and slow pointers technique is so beautiful.. I love how simple and easy but powerful it is..
  - Cycling Linked lists do not have ends.. that's the point... So don't look for a null next pointer :)

### Day 15: Stacks and Queues
 - Problem 1: Valid parentheses
   - Soo realising that I'm behind schedule! It gets harder for me that's for sure.. Anyways! I thought this problem was interesting and the way it went,I feel was kind of odd.. When I saw the statement I thought "Oh, yeah I wondered many times in the past how text editor and linters work!" So solving this was kind of a peek into how they work internally :) 
    I contributed a little to the 'Checkstyle' open source project, which uses advanced linting techniques. I never got to the point where I was involved long enough to pretend working on critical features like that but, solving this made me hope I could do it someday..
   - Anyhow, back to the problem.. I spare the details about the usual tests setup. I asked the interviewer my super coach Claude a few questions, like should I consider commas or nested parentheses. Of course the nested case I dreaded a little bit, I couldn't find a straight solution to it in my mind. My first try was overthought in my opinion.. I would first push every parentheses in a stack and then loop over while the stack was not empty, then inside the loop I would search for matching open/close brackets and remove them if they were matching.. ugh it's even complicated to write. This implementation passed a few simple cases like: '()' 
   "{}[]" but was not working at all with nested cases.. So I decided to ask for guidance to Claude. The right approach is rather different and way smarter :D
   - The idea if I recall correctly is to loop over the string with a classic for loop, push into the stack whenever an open bracket is found and if a closing bracket if found on the next iteration 'pop it' if another opening bracket is found just push it to the stack and again on the next iteration 'pop' whenever a matching bracket is found and check if the stack is empty. Whenever the stack is empty be it during an iteration or at the end, that means the string of parentheses is valid and every opening bracket found its closing bracket :] 
   - So.. I struggled to find the right logic as usual I was thinking and thinking and at some point I realised how much time I had spent on this and I started to feel the frustration and anger creeping up. BUT, this time.. I was able to control it and go back on track after a short break and breathing exercises... I thought "Ugh.. I sucks like always and I'm miserable I cannot do this.. blah blah.." All this negativity, I tried to smooth it.. that was one of the victores of the day I think.. 
   - I succeeded to get all the cases green, and submit to review to my coach Claude.. I was excited to have cracked the problem (maybe too much) on my own so I didn't even take the time to refactor.. I was surprised at myself to see how sloppy my code was! It looked like I was coding for the first time.. But... now I realise the message behind this sloppy code.. And to me it's even more powerful than controlling my frustration.. It means I focused more on getting it working than on a perfect solution that I would overthink and just never finish... I had done it and threw my perfectionism down the drain.. second victory...
   - Claude delivered its review... and the result was rather... let's say disappointing :( 
   My solution had a critical logic error and it wouldn't work in every cases... "Hmm... I thought - "But all the tests passe.. I don't get it". So I asked to claude.. "any tests cases that can assert what you're saying ?" I was very skeptical.. I couldn't doubt my tests.. my world would collapse.. So I defended my case and passes every case he was throwing at me.. So.. I thought.. "He's wrong...!" At that point I understood its limit.. (Sorry to all the AI that will read the following...I'm forever grateful for the help you provide..)
   - My solution was odd... It was considering only the natural order and the properties of the parentheses: "It starts with an opening and ends with a closing bracket". So.. In my algorithm, if after checking of opening brackets the stack was empty, that would mean the properties is not respected and thus the string not valid. I would return `false` right away.. And that logic confused my coach Claude and ChatGTP(hello old friend) both... But.. I stood my ground and.. In the end.. My solution was correct given the statement... I was nervous at first.. then relieved.. It turned out that the implementation was odd but that it could actually benefit me during a real interview. It shows that I came up with my own solution, that 'classic data' that are used to train IA didn't consider.. And that is valuable.. I didn't just copied a solution, I found one and a rather more efficient for these specific constraints.. 3rd victory.. I spent the whole morning on it.. But damn the amount of experience I harvested is invaluable.. \o/

Conclusion of the Day:
- Oh take it easy.. taking a step back makes you find odd solutions 
- Trust your instincts and your tests...
- Really... really.. forget about time if it is being easy on you. If you feel frustrated, breath and smooth it down..
- I'm starting to reap the sweat I've been sowing.. it feels good and reassures me: I'm on the right track 

### Day 16: Stacks and Queues
 - Problem 2: Implement a queue using stacks
   - Oh it happened again... I started this problem confident and light-hearted after writing the last log entry. As context, I was out all day, no fancy screen or stand just my laptop and any desk or table I could find. It all began with a misunderstanding. I read the problem, write de tests cases, make them all pass and thought : "This is a little too easy.. something's odd". So I asked my coach Claude:
   
      `If I enqueue(12) then enqueue(25), peek() should return 25 right ? The last element added? So the back ? Or the first element added (12) so the front ?`
 - Claude: [...] "peek() - should return 12, not 25"
 - *glurps* 
 So yeah, I coded everything.. everything was green but... I didn't solve what was expected... That was the "odd" thing in my mind, maybe I unconsciouly knew I was going the wrong way?
 - "Anyways..." I thought "It shouldn't be to hard to reverse it" - which is in turn, the point of the problem..! So I went ahead... with, in retrospective, I think, was an impatient mind... I was probably in "rushing mode" - "It was all green moments ago, it will be again in a blink" - Yeah that's right genius...
- So I tried and tried solving the problem, 1h, 2h, 3h, 4h.. you get the gist, at 5pm I still hadn't figure out the solution. Why? Am I stupid ? Am I too slow? Or... did I miss something ?
- A-ha... In between my attempts were many breaks, lunch, errands and everyting.. and It went on pretty smoothly until the last session. I found a cafe I decided to sit in and sip a soda, not really worried.
  - That is when, after around 45 min that I broke down. I realised that I couldn't figure it out, the solution was getting overcomplicated and I was nowhere close to passing all the test cases. Again, I was angry at myself. I deciced to ask for guidance to Claude, after roughly 4h of struggles... And then I saw, I was not wrong - I had found the trick to cracking the problem but, It was just at the wrong spot...
    - The trick to implementing a queue with 2 stacks is to have one stack stacking the elements pushed when the enqueue(element) method is called, and then when peek() OR dequeue() is called use the other stack `to push every element in the reverse order`, which is natural using the stack.pop() function. Here's the trick to achieve this:
      ```java 
        while(!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }
    ```
Brilliant by its simplicity and effectiveness, the only missing piece to make it complete is the call to ```stack2.isEmpty()``` before to make sure not to temper the order the elements in stack2 is case enqueue() and dequeue() are called alternatively. Let's write an example:

    - if stack2.isEmpty() is not checked before reversing the order:
        - fifoStack.enqueue(7)
            Adding element 7 to stack1[7]
        - fifoStack.enqueue(34)
            Adding element 34 to stack1[34, 7]
        - fifoStack.dequeue() removes the front (7)
            Filling stack2 by reversing backing stack [34, 7]
            stack1 is []
            stack2 filled [7, 34] - 7 is the top of stack2 and represent the front of the queue 
            stack2.pop() - removes 7 OK
        - fifoStack.enqueue(45)
            Adding element 45 to stack1[45]
        - fifoStack.dequeue()
            stack1 is []
            stack2 filled [45, 34] - 45 is now the top of stack 2 and reprensent the front of the queue 
            popped 45
        - stack2 [34] KO
        

 - So to prevent this the idea is kind of processing both stacks as batches, we wait for the queue (stack2) to be empty, before filling it again with the stack1 in reverse order. This guarantees we don't temper the order and we can use each operation safely.
 - Pfiouu this entry is getting too long and I've spent to much time on it already, messing with my plan again ^^. 
 - Sooo getting to the point of this, I think rushed the reimplementation and as a result, I didn't follow the plan and the practice: I skipped breaks, ignored the time spent, tried to hard to get it, was certain I was going the right direction, trusting my guts blindly... I guess I'm at a turning point again where I range between - Overthinking and Following my intuiton. Either of which should be used evenly... or it backfires.. hard!
 
Conclusion of the Day
    - Again... Never ignores the time! Time is not your enemy, it is actually your best ally to tell you that you're going the wrong way, listen to it.
    - Take a step back when you feel it gets overcomplicated.. you're not a genius doing rocket science, this is fundamentals, take a step back and get guidance when it gets to complex or too long.. (4 hours for god's sake...)
    - Take it easy... again... you are learning.. too much pressure explodes...
    - Alternate projects with the clock.. spending too much time on the same activity makes you grumpy and bitter... alternate makes you naturally take a step back and breath.

### Day 17: Binary Trees
 - Problem 1: Implement inorder, preorder, postorder traversals
   - Okayy It's been a few days now since I haven't been journaling about my eponyme Datastructure and Algorithm journey.. I've still been working on it and I feel I made progress with Binary Trees. For this topic, I've taken, let's say, a 'Chill approach'. I've basically never studied Binary Tree, at least not with the same depth I've been going for lately. Starting from Day 15 every concept is basically new to me.. So, my self sabotaging-imposter syndrom side has taken over, let's say it straight. Since I don't trust my brain power and intelligence and since the last freakout episode (Day #16), I thought I should take it easy and refrain from putting too much pressure on myself, as it is rather counter productive.
   - So I kinda liked that approach, no more dramatic turn or Mr hyde freakout, I just took my time. I was and still am taking a piece of paper when I want to draw and visualise a Tree. At the beginning I could't even draw a valid Binary Search Tree. I guess I just cannot apply something I read or discover right away like some people. I need to know every details, to go as deep as I can to plant in my brain every aspect of the thing I'm learning. If I don't do that, I feel that something is missing, that I cannot trust my thoughts. When I read a problem, I just don't know where to start if I didn't understand everything. 
   - Yesterday I tried to implement a in order traversal of a BST but using a simple text editor. I figured using my IDE kinda make it less effective since every time I type in a letter that damn assistant that I can't figure out how to disable pops the whole statement as suggestion. Most of the time it's correct but there's no point in copying the solution. So trying in the simple editor, at first I felt confused and like kind of 'defenseless'. Like the first time you try to jump in a pool and you know you've been learning how to swim with a safeguard but never tried on your own. Same, but worse.. I felt nothing was coming, blank page for a few minutes, I was panicking. Like that day 10 years ago for my google interview... Ugh.. Trauma.. So, I decided to get a hint to get started, cause heck, it's not a competition, I'm practicing so who cares how I start I just needed a boost. And it worked, I actually was able to implement an in order taversal with a few mistakes but I felt statisfied. No need to rush.. Anyways, that's how I do it now. I did the same with the preorder traversal. I tried by myself and got stuck, after 20 min I check the solution for a hint, and understood it. So.. I just have to accept for now that I need a boost. I don't think I'm stupid, I just lack the confidence to do it on my own from the start. So learning bit by bit grows that confidence, when I will feel confortable with all the fundamentals, maybe I will be able to come up with my solution for every problem I'd encounter. Right now, I'm not there yet. So I reckon it is more efficient to continue to learn concepts as deep as I need, get a boost when I feel like it, solve, move on and repeat. Chillax...
 
### Day 18 Binary Trees date: Some time around march-april 2025 
 - Problem 1: Implement inorder, preorder, postorder traversals
   - Trying to tacle the postOrder Traversal, I had a pretty rough night and when I got up I thought "I wil go easy today I feel tired..". So did I do ? Well I didn't listen to myself and went havoc on my brain :D. My plan was to try to use the knowledge I got with the inorder and preorder to implement the postorder by myself this time. But I don't know I wasn't able to think of using 2 stacks to solve this.
   - I got my brain stuck on trying to solve it with 1 stack and complex cases handling. I was convinced it was possible... After a few hours my finally 'gently' freaked out and thought terrible about myself again. But this time I did it to myself, I'm too stubborn.. anyways after a short episode of anger I try no to repeat the day 16 scene. So I went to the bedroom lied down and breath. Trying to take a step back, it worked pretty well and I was able to calm down and put things into perspective. After that I could resume to try to understand the technique and get a grasp on the logic. At night I could feel my brain evaluating on it and trying to make sense of it. I had a aha moment, just put into my brain that stacks are so useful to reverse the order of elements. Rather than trying to find something to crack by myself, I should use what I learning and apply new techniques. I think that's what I lack the most. I'm so focus on trying to succeed that in the moment It's like before an exam: You reviewed so much but then the day before you feel like you forgot everything. Except that, you are on exam day! And nothing comes out of your stupid brain!. So, I need to understand what's happening in these moments. I'm very likely to stressed and so focused on succeeding that I forget everything else. I think unconsciously I'm trying to prove something to myself and what happens is the opposite of the purpose. I fail
   - So how do I fix this ? I get like day 17, I need time. I'm actually not just learning computer sciences again, I'm teaching myself to accept my weaknesses, to accept myself and day by day I practice humbleness in the end. So.. As we say: "Rome wasn't build in a day" and I have a lot of thing to destroy before I can rebuild it. But I'm getting there...
   - Anyways, I finally understand the concept now, will I be able to remember and use it again when it is needed ? Let's see what happen with the next problem :)




        