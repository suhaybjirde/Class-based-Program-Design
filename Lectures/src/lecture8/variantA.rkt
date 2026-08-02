;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-advanced-reader.ss" "lang")((modname variantA) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #t #t none #f () #f)))
;; A Requirement is a function: Integer -> Boolean
;; Requirement examples

;; Integer -> Boolean
;; returns true if n is between 5 and 10 (exclusive)
(define (is-between-5-and-10 n)
  (and (> n 5) (< n 10)))

;; Integer -> Boolean
;; returns true if n is positive and odd
(define (is-positive-odd n)
  (and (positive? n) (odd? n)))

(define requirements
  (list even?
        is-between-5-and-10
        is-positive-odd))

;; satisfies? : (listof Integer) Requirement -> Boolean
;; Produce true if at least one number in nums satisfies req.
(check-expect (satisfies? (list 1 3 5) even?) false)
(check-expect (satisfies? (list 1 4 5) even?) true)
(check-expect (satisfies? (list 1 6 11) is-between-5-and-10) true)
(check-expect (satisfies? empty even?) false)

; (define (satisfies? nums req) false) ;; stub


;; Template
; (define (satisfies? nums req)
;   (cond
;     [(empty? nums) ...]
;     [else
;      (... (first nums)
;           (satisfies? (rest nums) req))]))

(define (satisfies? nums req)
  (cond
    [(empty? nums) false]
    [else
     (or (req (first nums))
         (satisfies? (rest nums) req))]))

;; satisfies-all? : (listof Integer) (listof Requirement) -> Boolean
;; Produce true if nums contains at least one number satisfying
;; every requirement in reqs.

;; Examples
(check-expect
 (satisfies-all? (list 2 7 9) requirements)
 true)

(check-expect
 (satisfies-all? (list 2 4 6) requirements)
 false)

(check-expect
 (satisfies-all? empty requirements)
 false)

(check-expect
 (satisfies-all? (list 1 2 3) empty)
 true)

; (define (satisfies-all? nums reqs) false) ;; stub

;; Template
; (define (satisfies-all? nums reqs)
;   (cond
;     [(empty? reqs) ...]
;     [else
;      (... (first reqs)
;           (satisfies-all? nums (rest reqs)))]))

(define (satisfies-all? nums reqs)
  (cond
    [(empty? reqs) true]
    [else
     (and (satisfies? nums (first reqs))
          (satisfies-all? nums (rest reqs)))]))


;; here is a shorter version using abstract functions
;;(define (satisfies-all? nums reqs)
;;  (andmap (lambda (req) (ormap req nums)) reqs))